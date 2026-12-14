package com.facebook.react.views.scroll;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.uimanager.C4806E;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4877y;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4800A;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4805D;
import com.facebook.react.uimanager.InterfaceC4809H;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p156N.AbstractC1618W;
import p353d3.AbstractC6007a;
import p381f4.C6469q;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6731v;
import p593w4.C9295a;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ViewGroupOnHierarchyChangeListenerC4925i extends HorizontalScrollView implements InterfaceC4805D, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC4924h, InterfaceC4809H, C4930n.c, C4930n.e, C4930n.a, C4930n.b, C4930n.d, InterfaceC4935s {

    /* JADX INFO: renamed from: U */
    private static final boolean f19525U = false;

    /* JADX INFO: renamed from: V */
    private static final String f19526V = "i";

    /* JADX INFO: renamed from: W */
    private static Field f19527W = null;

    /* JADX INFO: renamed from: a0 */
    private static boolean f19528a0 = false;

    /* JADX INFO: renamed from: A */
    private boolean f19529A;

    /* JADX INFO: renamed from: B */
    private int f19530B;

    /* JADX INFO: renamed from: C */
    private List f19531C;

    /* JADX INFO: renamed from: D */
    private boolean f19532D;

    /* JADX INFO: renamed from: E */
    private boolean f19533E;

    /* JADX INFO: renamed from: F */
    private int f19534F;

    /* JADX INFO: renamed from: G */
    private boolean f19535G;

    /* JADX INFO: renamed from: H */
    private int f19536H;

    /* JADX INFO: renamed from: I */
    private int f19537I;

    /* JADX INFO: renamed from: J */
    private InterfaceC4830W f19538J;

    /* JADX INFO: renamed from: K */
    private C4930n.g f19539K;

    /* JADX INFO: renamed from: L */
    private EnumC4800A f19540L;

    /* JADX INFO: renamed from: M */
    private long f19541M;

    /* JADX INFO: renamed from: N */
    private int f19542N;

    /* JADX INFO: renamed from: O */
    private View f19543O;

    /* JADX INFO: renamed from: P */
    private C4922f f19544P;

    /* JADX INFO: renamed from: Q */
    private int f19545Q;

    /* JADX INFO: renamed from: R */
    private int f19546R;

    /* JADX INFO: renamed from: S */
    private boolean f19547S;

    /* JADX INFO: renamed from: T */
    private boolean f19548T;

    /* JADX INFO: renamed from: a */
    private int f19549a;

    /* JADX INFO: renamed from: b */
    private final C4923g f19550b;

    /* JADX INFO: renamed from: c */
    private final OverScroller f19551c;

    /* JADX INFO: renamed from: d */
    private final C4933q f19552d;

    /* JADX INFO: renamed from: e */
    private final Rect f19553e;

    /* JADX INFO: renamed from: f */
    private final ValueAnimator f19554f;

    /* JADX INFO: renamed from: i */
    private Rect f19555i;

    /* JADX INFO: renamed from: n */
    private AbstractC4937u f19556n;

    /* JADX INFO: renamed from: o */
    private boolean f19557o;

    /* JADX INFO: renamed from: p */
    private Rect f19558p;

    /* JADX INFO: renamed from: q */
    private EnumC6731v f19559q;

    /* JADX INFO: renamed from: r */
    private boolean f19560r;

    /* JADX INFO: renamed from: s */
    private boolean f19561s;

    /* JADX INFO: renamed from: t */
    private Runnable f19562t;

    /* JADX INFO: renamed from: u */
    private boolean f19563u;

    /* JADX INFO: renamed from: v */
    private boolean f19564v;

    /* JADX INFO: renamed from: w */
    private boolean f19565w;

    /* JADX INFO: renamed from: x */
    private String f19566x;

    /* JADX INFO: renamed from: y */
    private Drawable f19567y;

    /* JADX INFO: renamed from: z */
    private int f19568z;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float f19569a;

        a(float f10) {
            this.f19569a = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroupOnHierarchyChangeListenerC4925i.this.f19562t = null;
            int iSignum = (int) Math.signum(this.f19569a);
            if (ViewGroupOnHierarchyChangeListenerC4925i.this.f19529A) {
                iSignum = 0;
            }
            ViewGroupOnHierarchyChangeListenerC4925i.this.m21444y(iSignum);
            ViewGroupOnHierarchyChangeListenerC4925i.this.m21415D(iSignum, 0);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private boolean f19571a = false;

        /* JADX INFO: renamed from: b */
        private int f19572b = 0;

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewGroupOnHierarchyChangeListenerC4925i.this.f19557o) {
                ViewGroupOnHierarchyChangeListenerC4925i.this.f19557o = false;
                this.f19572b = 0;
                ViewGroupOnHierarchyChangeListenerC4925i.this.postOnAnimationDelayed(this, 20L);
                return;
            }
            C4930n.m21583v(ViewGroupOnHierarchyChangeListenerC4925i.this);
            int i10 = this.f19572b + 1;
            this.f19572b = i10;
            if (i10 >= 3) {
                ViewGroupOnHierarchyChangeListenerC4925i.this.f19562t = null;
                if (ViewGroupOnHierarchyChangeListenerC4925i.this.f19565w) {
                    C4930n.m21572j(ViewGroupOnHierarchyChangeListenerC4925i.this);
                }
                C4930n.m21578p(ViewGroupOnHierarchyChangeListenerC4925i.this);
                ViewGroupOnHierarchyChangeListenerC4925i.this.m21440t();
                return;
            }
            if (ViewGroupOnHierarchyChangeListenerC4925i.this.f19561s && !this.f19571a) {
                this.f19571a = true;
                ViewGroupOnHierarchyChangeListenerC4925i.this.m21444y(0);
            }
            ViewGroupOnHierarchyChangeListenerC4925i.this.postOnAnimationDelayed(this, 20L);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19574a;

        static {
            int[] iArr = new int[EnumC6731v.values().length];
            f19574a = iArr;
            try {
                iArr[EnumC6731v.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19574a[EnumC6731v.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19574a[EnumC6731v.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ViewGroupOnHierarchyChangeListenerC4925i(Context context, InterfaceC4917a interfaceC4917a) {
        super(context);
        this.f19549a = Integer.MIN_VALUE;
        this.f19550b = new C4923g();
        this.f19552d = new C4933q();
        this.f19553e = new Rect();
        this.f19554f = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        this.f19555i = new Rect();
        this.f19559q = EnumC6731v.SCROLL;
        this.f19561s = false;
        this.f19564v = true;
        this.f19568z = 0;
        this.f19529A = false;
        this.f19530B = 0;
        this.f19532D = true;
        this.f19533E = true;
        this.f19534F = 0;
        this.f19535G = false;
        this.f19536H = -1;
        this.f19537I = -1;
        this.f19538J = null;
        this.f19540L = EnumC4800A.AUTO;
        this.f19541M = 0L;
        this.f19542N = 0;
        this.f19545Q = 0;
        this.f19546R = 0;
        this.f19547S = false;
        this.f19548T = true;
        AbstractC1618W.m6104i0(this, new C4928l());
        this.f19551c = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
        m21416E();
    }

    /* JADX INFO: renamed from: A */
    private int m21413A(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f19534F);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    /* JADX INFO: renamed from: B */
    private int m21414B(View view) {
        view.getDrawingRect(this.f19553e);
        offsetDescendantRectToMyCoords(view, this.f19553e);
        return computeScrollDeltaToGetChildRectOnScreen(this.f19553e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m21415D(int i10, int i11) {
        if (f19525U) {
            AbstractC1026a.m3967r(f19526V, "handlePostTouchScrolling[%d] velocityX %d velocityY %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (this.f19562t != null) {
            return;
        }
        if (this.f19565w) {
            C4930n.m21571i(this, i10, i11);
        }
        this.f19557o = false;
        b bVar = new b();
        this.f19562t = bVar;
        postOnAnimationDelayed(bVar, 20L);
    }

    /* JADX INFO: renamed from: E */
    private void m21416E() {
        this.f19555i = new Rect();
        this.f19556n = null;
        this.f19557o = false;
        this.f19558p = null;
        this.f19559q = C1212b.m4562u() ? EnumC6731v.VISIBLE : EnumC6731v.SCROLL;
        this.f19560r = false;
        this.f19561s = false;
        this.f19562t = null;
        this.f19563u = false;
        this.f19564v = true;
        this.f19565w = false;
        this.f19566x = null;
        this.f19567y = null;
        this.f19568z = 0;
        this.f19529A = false;
        this.f19530B = 0;
        this.f19531C = null;
        this.f19532D = true;
        this.f19533E = true;
        this.f19534F = 0;
        this.f19535G = false;
        this.f19536H = -1;
        this.f19537I = -1;
        this.f19538J = null;
        this.f19539K = new C4930n.g();
        this.f19540L = EnumC4800A.AUTO;
        this.f19541M = 0L;
        this.f19542N = 0;
        this.f19543O = null;
        this.f19544P = null;
        this.f19545Q = 0;
        this.f19546R = 0;
        this.f19548T = true;
    }

    /* JADX INFO: renamed from: F */
    private boolean m21417F() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: G */
    private boolean m21418G(View view, View view2) {
        if (view2 != null && view != null) {
            for (ViewParent parent = view2.getParent(); parent != null && parent.getParent() != null; parent = parent.getParent()) {
                if (parent == view) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    private boolean m21419H(View view) {
        int iM21414B = m21414B(view);
        view.getDrawingRect(this.f19553e);
        return iM21414B != 0 && Math.abs(iM21414B) < this.f19553e.width() / 2;
    }

    /* JADX INFO: renamed from: I */
    private boolean m21420I() {
        return false;
    }

    /* JADX INFO: renamed from: J */
    private boolean m21421J(View view) {
        return m21414B(view) == 0;
    }

    /* JADX INFO: renamed from: K */
    private int m21422K(int i10) {
        return getFlingAnimator() == this.f19554f ? C4930n.m21581s(this, i10, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x : C4930n.m21576n(this, getScrollX(), getReactScrollViewScrollState().m21591d().x, i10) + m21456z(i10);
    }

    /* JADX INFO: renamed from: L */
    private void m21423L(int i10, int i11) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f19551c;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = this.f19551c.getCurrX();
        boolean zComputeScrollOffset = this.f19551c.computeScrollOffset();
        this.f19551c.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo((this.f19551c.getCurrX() - currX) + i10, getScrollY());
            return;
        }
        this.f19551c.fling(i10, getScrollY(), (int) (this.f19551c.getCurrVelocity() * Math.signum(this.f19551c.getFinalX() - this.f19551c.getStartX())), 0, 0, i11, 0, 0);
    }

    /* JADX INFO: renamed from: P */
    private void m21424P(View view) {
        int iM21414B = m21414B(view);
        if (iM21414B != 0) {
            scrollBy(iM21414B, 0);
        }
    }

    /* JADX INFO: renamed from: R */
    private void m21425R(int i10, int i11) {
        if (f19525U) {
            AbstractC1026a.m3967r(f19526V, "setPendingContentOffsets[%d] x %d y %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (m21417F()) {
            this.f19536H = -1;
            this.f19537I = -1;
        } else {
            this.f19536H = i10;
            this.f19537I = i11;
        }
    }

    /* JADX INFO: renamed from: S */
    private void m21426S(int i10) {
        if (f19525U) {
            AbstractC1026a.m3966q(f19526V, "smoothScrollAndSnap[%d] velocity %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        double snapInterval = getSnapInterval();
        double dM21576n = C4930n.m21576n(this, getScrollX(), getReactScrollViewScrollState().m21591d().x, i10);
        double dM21422K = m21422K(i10);
        double d10 = dM21576n / snapInterval;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(dM21422K / snapInterval);
        if (i10 > 0 && iCeil == iFloor) {
            iCeil++;
        } else if (i10 < 0 && iFloor == iCeil) {
            iFloor--;
        }
        if (i10 > 0 && iRound < iCeil && iRound2 > iFloor) {
            iRound = iCeil;
        } else if (i10 < 0 && iRound > iFloor && iRound2 < iCeil) {
            iRound = iFloor;
        }
        double d11 = ((double) iRound) * snapInterval;
        if (d11 != dM21576n) {
            this.f19557o = true;
            mo21453d((int) d11, getScrollY());
        }
    }

    /* JADX INFO: renamed from: T */
    private void m21427T(int i10) {
        if (f19525U) {
            AbstractC1026a.m3966q(f19526V, "smoothScrollToNextPage[%d] direction %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        int width = getWidth();
        int scrollX = getScrollX();
        int i11 = scrollX / width;
        if (scrollX % width != 0) {
            i11++;
        }
        int i12 = i10 == 17 ? i11 - 1 : i11 + 1;
        if (i12 < 0) {
            i12 = 0;
        }
        mo21453d(i12 * width, getScrollY());
        m21415D(0, 0);
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private OverScroller getOverScrollerFromParent() {
        if (!f19528a0) {
            f19528a0 = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                f19527W = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                AbstractC1026a.m3944F(f19526V, "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f19527W;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    AbstractC1026a.m3944F(f19526V, "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from HorizontalScrollView!", e10);
            }
        }
        return overScroller;
    }

    private int getSnapInterval() {
        int i10 = this.f19530B;
        return i10 != 0 ? i10 : getWidth();
    }

    /* JADX INFO: renamed from: r */
    private void m21438r(int i10, int i11, int i12, int i13) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().end();
        }
        int i14 = i11 - i10;
        int scrollX = i14 - (i13 - getScrollX());
        scrollTo(scrollX, getScrollY());
        m21423L(scrollX, i14 - getWidth());
    }

    /* JADX INFO: renamed from: s */
    private void m21439s() {
        Runnable runnable = this.f19562t;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f19562t = null;
            getFlingAnimator().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m21440t() {
        if (m21420I()) {
            AbstractC6007a.m25537c(null);
            AbstractC6007a.m25537c(this.f19566x);
            throw null;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m21441u() {
        if (m21420I()) {
            AbstractC6007a.m25537c(null);
            AbstractC6007a.m25537c(this.f19566x);
            throw null;
        }
    }

    /* JADX INFO: renamed from: v */
    private static HorizontalScrollView m21442v(View view, MotionEvent motionEvent) {
        return m21443w(view, motionEvent, true);
    }

    /* JADX INFO: renamed from: w */
    private static HorizontalScrollView m21443w(View view, MotionEvent motionEvent, boolean z10) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z10 && (view instanceof HorizontalScrollView) && AbstractC1618W.m6076P(view) && (view instanceof ViewGroupOnHierarchyChangeListenerC4925i) && ((ViewGroupOnHierarchyChangeListenerC4925i) view).f19564v) {
            return (HorizontalScrollView) view;
        }
        if (view instanceof ViewGroup) {
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 >= viewGroup.getChildCount()) {
                    break;
                }
                HorizontalScrollView horizontalScrollViewM21443w = m21443w(viewGroup.getChildAt(i10), motionEvent, false);
                if (horizontalScrollViewM21443w != null) {
                    return horizontalScrollViewM21443w;
                }
                i10++;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m21444y(int i10) {
        int scrollX;
        int iMin;
        int iMax;
        int iIntValue;
        OverScroller overScroller;
        if (f19525U) {
            AbstractC1026a.m3966q(f19526V, "smoothScrollAndSnap[%d] velocityX %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f19530B == 0 && this.f19531C == null && this.f19534F == 0) {
            m21426S(i10);
            return;
        }
        boolean z10 = getFlingAnimator() != this.f19554f;
        int iMax2 = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int iM21422K = m21422K(i10);
        if (this.f19529A) {
            iM21422K = getScrollX();
        }
        int width = (getWidth() - AbstractC1618W.m6060B(this)) - AbstractC1618W.m6058A(this);
        if (getLayoutDirection() == 1) {
            iM21422K = iMax2 - iM21422K;
            scrollX = -i10;
        } else {
            scrollX = i10;
        }
        List list = this.f19531C;
        if (list == null || list.isEmpty()) {
            int i11 = this.f19534F;
            if (i11 != 0) {
                int i12 = this.f19530B;
                if (i12 > 0) {
                    double d10 = ((double) iM21422K) / ((double) i12);
                    double dFloor = Math.floor(d10);
                    int i13 = this.f19530B;
                    int iMax3 = Math.max(m21413A(i11, (int) (dFloor * ((double) i13)), i13, width), 0);
                    int i14 = this.f19534F;
                    double dCeil = Math.ceil(d10);
                    int i15 = this.f19530B;
                    iMin = Math.min(m21413A(i14, (int) (dCeil * ((double) i15)), i15, width), iMax2);
                    iMax2 = iMax2;
                    iMax = iMax3;
                    iIntValue = 0;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = iMax2;
                    int i16 = iMin2;
                    int i17 = 0;
                    int iMax4 = 0;
                    for (int i18 = 0; i18 < viewGroup.getChildCount(); i18++) {
                        View childAt = viewGroup.getChildAt(i18);
                        int iM21413A = m21413A(this.f19534F, childAt.getLeft(), childAt.getWidth(), width);
                        if (iM21413A <= iM21422K && iM21422K - iM21413A < iM21422K - i17) {
                            i17 = iM21413A;
                        }
                        if (iM21413A >= iM21422K && iM21413A - iM21422K < i16 - iM21422K) {
                            i16 = iM21413A;
                        }
                        iMin2 = Math.min(iMin2, iM21413A);
                        iMax4 = Math.max(iMax4, iM21413A);
                    }
                    iMax = Math.max(i17, iMin2);
                    iMin = Math.min(i16, iMax4);
                }
            } else {
                double snapInterval = getSnapInterval();
                double d11 = ((double) iM21422K) / snapInterval;
                int iFloor = (int) (Math.floor(d11) * snapInterval);
                iMin = Math.min((int) (Math.ceil(d11) * snapInterval), iMax2);
                iMax = iFloor;
            }
            iIntValue = 0;
        } else {
            iIntValue = ((Integer) this.f19531C.get(0)).intValue();
            List list2 = this.f19531C;
            iMax2 = ((Integer) list2.get(list2.size() - 1)).intValue();
            iMin = iMax2;
            iMax = 0;
            for (int i19 = 0; i19 < this.f19531C.size(); i19++) {
                int iIntValue2 = ((Integer) this.f19531C.get(i19)).intValue();
                if (iIntValue2 <= iM21422K && iM21422K - iIntValue2 < iM21422K - iMax) {
                    iMax = iIntValue2;
                }
                if (iIntValue2 >= iM21422K && iIntValue2 - iM21422K < iMin - iM21422K) {
                    iMin = iIntValue2;
                }
            }
        }
        int i20 = iM21422K - iMax;
        int i21 = iMin - iM21422K;
        int i22 = Math.abs(i20) < Math.abs(i21) ? iMax : iMin;
        int scrollX2 = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX2 = iMax2 - scrollX2;
        }
        if (this.f19533E || iM21422K < iMax2) {
            if (this.f19532D || iM21422K > iIntValue) {
                if (scrollX > 0) {
                    if (!z10) {
                        scrollX += (int) (((double) i21) * 10.0d);
                    }
                    iM21422K = iMin;
                } else if (scrollX < 0) {
                    if (!z10) {
                        scrollX -= (int) (((double) i20) * 10.0d);
                    }
                    iM21422K = iMax;
                } else {
                    iM21422K = i22;
                }
            } else if (scrollX2 > iIntValue) {
                iM21422K = iIntValue;
            }
        } else if (scrollX2 < iMax2) {
            iM21422K = iMax2;
        }
        int iMin3 = Math.min(Math.max(0, iM21422K), iMax2);
        if (getLayoutDirection() == 1) {
            iMin3 = iMax2 - iMin3;
            scrollX = -scrollX;
        }
        int i23 = iMin3;
        if (z10 || (overScroller = this.f19551c) == null) {
            mo21453d(i23, getScrollY());
            return;
        }
        this.f19557o = true;
        int scrollX3 = getScrollX();
        int scrollY = getScrollY();
        if (scrollX == 0) {
            scrollX = i23 - getScrollX();
        }
        overScroller.fling(scrollX3, scrollY, scrollX, 0, i23, i23, 0, 0, (i23 == 0 || i23 == iMax2) ? width / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: C */
    protected void m21445C(MotionEvent motionEvent) {
        if (!C1212b.m4531F()) {
            C6469q.m27514b(this, motionEvent);
        }
        C4930n.m21566d(this);
        this.f19560r = true;
        this.f19547S = false;
        m21441u();
        getFlingAnimator().cancel();
    }

    /* JADX INFO: renamed from: M */
    void m21446M() {
        m21416E();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        m21428V();
    }

    /* JADX INFO: renamed from: N */
    protected void m21447N(View view, View view2) {
        super.requestChildFocus(view, view2);
    }

    /* JADX INFO: renamed from: O */
    protected void m21448O(int i10, int i11) {
        scrollTo(i10, i11);
    }

    /* JADX INFO: renamed from: Q */
    public void m21449Q(float f10, int i10) {
        C4834a.m21099u(this, EnumC6718i.values()[i10], Float.isNaN(f10) ? null : new C4874v(C4878z.m21279g(f10), EnumC4875w.POINT));
    }

    /* JADX INFO: renamed from: U */
    public void m21450U() {
        mo20990c(null);
    }

    @Override // com.facebook.react.views.scroll.C4930n.a
    /* JADX INFO: renamed from: a */
    public void mo21451a(int i10, int i11) {
        this.f19554f.cancel();
        int iM21575m = C4930n.m21575m(getContext());
        this.f19554f.setDuration(iM21575m).setIntValues(i10, i11);
        this.f19554f.start();
        if (this.f19565w) {
            C4930n.m21571i(this, iM21575m > 0 ? (i11 - i10) / iM21575m : 0, 0);
            C4930n.m21563a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        if (!this.f19561s || this.f19535G) {
            super.addFocusables(arrayList, i10, i11);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i10, i11);
        for (View view : arrayList2) {
            if (m21421J(view) || mo21412e(view) || view.isFocused()) {
                arrayList.add(view);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public boolean arrowScroll(int i10) {
        if (!this.f19561s) {
            return super.arrowScroll(i10);
        }
        boolean z10 = true;
        this.f19535G = true;
        if (getChildCount() > 0) {
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i10);
            if (m21418G(getContentView(), viewFindNextFocus)) {
                if (!m21421J(viewFindNextFocus) && !m21419H(viewFindNextFocus)) {
                    m21427T(i10);
                }
                viewFindNextFocus.requestFocus();
            } else {
                m21427T(i10);
            }
        } else {
            z10 = false;
        }
        this.f19535G = false;
        return z10;
    }

    @Override // com.facebook.react.views.scroll.C4930n.d
    /* JADX INFO: renamed from: b */
    public void mo21452b(int i10, int i11) {
        scrollTo(i10, i11);
        m21423L(i10, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: c */
    public void mo20990c(Set set) {
        if (this.f19563u) {
            C9295a.m39818b(0L, "ReactHorizontalScrollView.updateClippingRect");
            try {
                AbstractC6007a.m25537c(this.f19558p);
                C4806E.m20992a(this, this.f19558p);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof InterfaceC4805D) {
                    ((InterfaceC4805D) contentView).mo20990c(set);
                }
            } finally {
                C9295a.m39822f(0L);
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f19564v && super.canScrollHorizontally(i10);
    }

    @Override // com.facebook.react.views.scroll.C4930n.d
    /* JADX INFO: renamed from: d */
    public void mo21453d(int i10, int i11) {
        C4930n.m21582u(this, i10, i11);
        m21425R(i10, i11);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (!this.f19564v || !EnumC4800A.m20950c(this.f19540L)) {
            return false;
        }
        if (motionEvent.getActionMasked() == 8) {
            float axisValue = motionEvent.getAxisValue(10);
            if (axisValue != 0.0f) {
                m21441u();
                boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                if (!zDispatchGenericMotionEvent || (!this.f19561s && this.f19530B == 0 && this.f19531C == null && this.f19534F == 0)) {
                    m21415D(0, 0);
                    return zDispatchGenericMotionEvent;
                }
                Runnable runnable = this.f19562t;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.f19562t = null;
                }
                a aVar = new a(axisValue);
                this.f19562t = aVar;
                postOnAnimationDelayed(aVar, 20L);
                return zDispatchGenericMotionEvent;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f19568z != 0) {
            View contentView = getContentView();
            if (this.f19567y != null && contentView != null && contentView.getRight() < getWidth()) {
                this.f19567y.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                this.f19567y.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4924h
    /* JADX INFO: renamed from: e */
    public boolean mo21412e(View view) {
        int iM21414B = m21414B(view);
        view.getDrawingRect(this.f19553e);
        return iM21414B != 0 && Math.abs(iM21414B) < this.f19553e.width();
    }

    @Override // android.widget.HorizontalScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f19564v || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4809H
    /* JADX INFO: renamed from: f */
    public void mo20994f(int i10, int i11, int i12, int i13) {
        this.f19555i.set(i10, i11, i12, i13);
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i10) {
        int i11;
        if (f19525U) {
            AbstractC1026a.m3966q(f19526V, "fling[%d] velocityX %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        if (this.f19561s) {
            m21444y(i10);
            i11 = i10;
        } else if (this.f19551c != null) {
            i11 = i10;
            this.f19551c.fling(getScrollX(), getScrollY(), i11, 0, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, 0, ((getWidth() - AbstractC1618W.m6060B(this)) - AbstractC1618W.m6058A(this)) / 2, 0);
            AbstractC1618W.m6086Z(this);
        } else {
            i11 = i10;
            super.fling(i11);
        }
        m21415D(i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewM21573k;
        View viewFocusSearch = super.focusSearch(view, i10);
        return (!C1212b.m4551j() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewM21573k = C4930n.m21573k(this, view, i10)) == null) ? viewFocusSearch : viewM21573k;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: g */
    public void mo20991g(Rect rect) {
        rect.set((Rect) AbstractC6007a.m25537c(this.f19558p));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    public int getFadingEdgeLengthEnd() {
        return this.f19546R;
    }

    public int getFadingEdgeLengthStart() {
        return this.f19545Q;
    }

    @Override // com.facebook.react.views.scroll.C4930n.a
    public ValueAnimator getFlingAnimator() {
        return this.f19554f;
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public long getLastScrollDispatchTime() {
        return this.f19541M;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected float getLeftFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.f19546R : this.f19545Q) / Math.max(this.f19545Q, this.f19546R);
    }

    @Override // com.facebook.react.uimanager.InterfaceC4808G
    public String getOverflow() {
        int i10 = c.f19574a[this.f19559q.ordinal()];
        if (i10 == 1) {
            return "hidden";
        }
        if (i10 == 2) {
            return "scroll";
        }
        if (i10 != 3) {
            return null;
        }
        return "visible";
    }

    @Override // com.facebook.react.uimanager.InterfaceC4809H
    public Rect getOverflowInset() {
        return this.f19555i;
    }

    public EnumC4800A getPointerEvents() {
        return this.f19540L;
    }

    @Override // com.facebook.react.views.scroll.C4930n.c
    public C4930n.g getReactScrollViewScrollState() {
        return this.f19539K;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    public boolean getRemoveClippedSubviews() {
        return this.f19563u;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected float getRightFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.f19545Q : this.f19546R) / Math.max(this.f19545Q, this.f19546R);
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4924h
    public boolean getScrollEnabled() {
        return this.f19564v;
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public int getScrollEventThrottle() {
        return this.f19542N;
    }

    @Override // com.facebook.react.views.scroll.C4930n.e
    public InterfaceC4830W getStateWrapper() {
        return this.f19538J;
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4935s
    public AbstractC4937u getVirtualViewContainerState() {
        if (this.f19556n == null) {
            this.f19556n = AbstractC4937u.m21622a(this);
        }
        return this.f19556n;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19563u) {
            m21450U();
        }
        C4922f c4922f = this.f19544P;
        if (c4922f != null) {
            c4922f.m21404f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f19543O = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f19543O;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.f19543O = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4922f c4922f = this.f19544P;
        if (c4922f != null) {
            c4922f.m21405g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f19559q != EnumC6731v.VISIBLE) {
            C4834a.m21080a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(AbstractC4683k.f18813y);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f19564v) {
            return false;
        }
        if (motionEvent.getAction() == 0 && m21442v(this, motionEvent) != null) {
            return false;
        }
        if (!EnumC4800A.m20950c(this.f19540L)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                m21445C(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            AbstractC1026a.m3945G("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        OverScroller overScroller;
        boolean z11 = f19525U;
        if (z11) {
            AbstractC1026a.m3968s(f19526V, "onLayout[%d] l %d t %d r %d b %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        int i14 = this.f19549a;
        if (i14 != Integer.MIN_VALUE && (overScroller = this.f19551c) != null && i14 != overScroller.getFinalX() && !this.f19551c.isFinished()) {
            if (z11) {
                AbstractC1026a.m3966q(f19526V, "onLayout[%d] scroll hack enabled: reset to previous scrollX position of %d", Integer.valueOf(getId()), Integer.valueOf(this.f19549a));
            }
            OverScroller overScroller2 = this.f19551c;
            overScroller2.startScroll(this.f19549a, overScroller2.getFinalY(), 0, 0);
            this.f19551c.forceFinished(true);
            this.f19549a = Integer.MIN_VALUE;
        }
        if (m21417F()) {
            int scrollX = this.f19536H;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f19537I;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        C4930n.m21565c(this);
        AbstractC4937u abstractC4937u = this.f19556n;
        if (abstractC4937u != null) {
            abstractC4937u.m21634m();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f19543O == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            m21438r(i10, i12, i14, i16);
        }
        C4930n.m21564b(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        OverScroller overScroller;
        C4877y.m21277a(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (f19525U) {
            AbstractC1026a.m3967r(f19526V, "onMeasure[%d] measured width: %d measured height: %d", Integer.valueOf(getId()), Integer.valueOf(size), Integer.valueOf(size2));
        }
        boolean z10 = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z10 || (overScroller = this.f19551c) == null) {
            return;
        }
        this.f19549a = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int iMax;
        if (f19525U) {
            AbstractC1026a.m3968s(f19526V, "onOverScrolled[%d] scrollX %d scrollY %d clampedX %b clampedY %b", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Boolean.valueOf(z11));
        }
        OverScroller overScroller = this.f19551c;
        if (overScroller != null && !overScroller.isFinished() && this.f19551c.getCurrX() != this.f19551c.getFinalX() && i10 >= (iMax = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            this.f19551c.abortAnimation();
            i10 = iMax;
        }
        if (C1212b.m4531F() && z10 && !this.f19547S) {
            C4930n.m21568f(this, 0.0f, 0.0f);
            this.f19547S = true;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        if (f19525U) {
            AbstractC1026a.m3968s(f19526V, "onScrollChanged[%d] x %d y %d oldx %d oldy %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        C9295a.m39818b(0L, "ReactHorizontalScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f19557o = true;
            if (this.f19550b.m21411c(i10, i11)) {
                if (this.f19563u) {
                    m21450U();
                }
                C4930n.m21584x(this, this.f19550b.m21409a(), this.f19550b.m21410b());
                AbstractC4937u abstractC4937u = this.f19556n;
                if (abstractC4937u != null) {
                    abstractC4937u.m21634m();
                }
            }
        } finally {
            C9295a.m39822f(0L);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f19563u) {
            m21450U();
        }
        AbstractC4937u abstractC4937u = this.f19556n;
        if (abstractC4937u != null) {
            abstractC4937u.m21634m();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19564v || !EnumC4800A.m20949b(this.f19540L)) {
            return false;
        }
        this.f19552d.m21616a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f19560r) {
            C4930n.m21583v(this);
            float fM21617b = this.f19552d.m21617b();
            float fM21618c = this.f19552d.m21618c();
            C4930n.m21567e(this, fM21617b, fM21618c);
            if (!C1212b.m4531F()) {
                C6469q.m27513a(this, motionEvent);
            }
            this.f19560r = false;
            m21415D(Math.round(fM21617b), Math.round(fM21618c));
        }
        if (actionMasked == 0) {
            m21439s();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView
    public boolean pageScroll(int i10) {
        boolean zPageScroll = super.pageScroll(i10);
        if (this.f19561s && zPageScroll) {
            m21415D(0, 0);
        }
        return zPageScroll;
    }

    /* JADX INFO: renamed from: q */
    public void m21454q() {
        OverScroller overScroller = this.f19551c;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f19551c.abortAnimation();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && !this.f19561s && this.f19548T) {
            m21424P(view2);
        }
        m21447N(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        if (this.f19548T) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        if (f19525U) {
            AbstractC1026a.m3967r(f19526V, "scrollTo[%d] x %d y %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        super.scrollTo(i10, i11);
        C4930n.m21583v(this);
        m21425R(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        m21449Q(f10, EnumC6718i.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C4834a.m21100v(this, str == null ? null : EnumC6720k.m29495b(str));
    }

    public void setDecelerationRate(float f10) {
        getReactScrollViewScrollState().m21599l(f10);
        OverScroller overScroller = this.f19551c;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    public void setDisableIntervalMomentum(boolean z10) {
        this.f19529A = z10;
    }

    public void setEndFillColor(int i10) {
        if (i10 != this.f19568z) {
            this.f19568z = i10;
            this.f19567y = new ColorDrawable(this.f19568z);
        }
    }

    public void setFadingEdgeLengthEnd(int i10) {
        this.f19546R = i10;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i10) {
        this.f19545Q = i10;
        invalidate();
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public void setLastScrollDispatchTime(long j10) {
        this.f19541M = j10;
    }

    public void setMaintainVisibleContentPosition(C4922f.a aVar) {
        C4922f c4922f;
        if (aVar != null && this.f19544P == null) {
            C4922f c4922f2 = new C4922f(this, true);
            this.f19544P = c4922f2;
            c4922f2.m21404f();
        } else if (aVar == null && (c4922f = this.f19544P) != null) {
            c4922f.m21405g();
            this.f19544P = null;
        }
        C4922f c4922f3 = this.f19544P;
        if (c4922f3 != null) {
            c4922f3.m21403e(aVar);
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f19559q = EnumC6731v.SCROLL;
        } else {
            EnumC6731v enumC6731vM29539b = EnumC6731v.m29539b(str);
            if (enumC6731vM29539b == null) {
                enumC6731vM29539b = C1212b.m4562u() ? EnumC6731v.VISIBLE : EnumC6731v.SCROLL;
            }
            this.f19559q = enumC6731vM29539b;
        }
        invalidate();
    }

    public void setPagingEnabled(boolean z10) {
        this.f19561s = z10;
    }

    public void setPointerEvents(EnumC4800A enumC4800A) {
        this.f19540L = enumC4800A;
    }

    @Override // com.facebook.react.views.scroll.C4930n.c
    public void setReactScrollViewScrollState(C4930n.g gVar) {
        this.f19539K = gVar;
        if (C1212b.m4563v() || C1212b.m4538M()) {
            Point pointM21592e = gVar.m21592e();
            m21448O(pointM21592e.x, pointM21592e.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (C1212b.m4546e()) {
            return;
        }
        if (z10 && this.f19558p == null) {
            this.f19558p = new Rect();
        }
        this.f19563u = z10;
        m21450U();
    }

    public void setScrollEnabled(boolean z10) {
        this.f19564v = z10;
    }

    public void setScrollEventThrottle(int i10) {
        this.f19542N = i10;
    }

    public void setScrollPerfTag(String str) {
        this.f19566x = str;
    }

    public void setScrollsChildToFocus(boolean z10) {
        this.f19548T = z10;
    }

    public void setSendMomentumEvents(boolean z10) {
        this.f19565w = z10;
    }

    public void setSnapInterval(int i10) {
        this.f19530B = i10;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f19531C = list;
    }

    public void setSnapToAlignment(int i10) {
        this.f19534F = i10;
    }

    public void setSnapToEnd(boolean z10) {
        this.f19533E = z10;
    }

    public void setSnapToStart(boolean z10) {
        this.f19532D = z10;
    }

    public void setStateWrapper(InterfaceC4830W interfaceC4830W) {
        this.f19538J = interfaceC4830W;
    }

    /* JADX INFO: renamed from: x */
    public void m21455x() {
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: z */
    public int m21456z(int i10) {
        return C4930n.m21581s(this, i10, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }

    /* JADX INFO: renamed from: V */
    private void m21428V() {
    }
}
