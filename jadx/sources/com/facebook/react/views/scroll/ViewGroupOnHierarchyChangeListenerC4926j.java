package com.facebook.react.views.scroll;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4806E;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4877y;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4800A;
import com.facebook.react.uimanager.InterfaceC4805D;
import com.facebook.react.uimanager.InterfaceC4809H;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p156N.AbstractC1618W;
import p353d3.AbstractC6007a;
import p381f4.C6469q;
import p405h4.EnumC6731v;
import p593w4.C9295a;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class ViewGroupOnHierarchyChangeListenerC4926j extends NestedScrollView implements InterfaceC4805D, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC4924h, InterfaceC4809H, C4930n.c, C4930n.e, C4930n.a, C4930n.b, C4930n.d, InterfaceC4935s {

    /* JADX INFO: renamed from: D0 */
    private static Field f19575D0 = null;

    /* JADX INFO: renamed from: E0 */
    private static boolean f19576E0 = false;

    /* JADX INFO: renamed from: A0 */
    private int f19577A0;

    /* JADX INFO: renamed from: B0 */
    private boolean f19578B0;

    /* JADX INFO: renamed from: C0 */
    private boolean f19579C0;

    /* JADX INFO: renamed from: N */
    private final C4923g f19580N;

    /* JADX INFO: renamed from: O */
    private final OverScroller f19581O;

    /* JADX INFO: renamed from: P */
    private final C4933q f19582P;

    /* JADX INFO: renamed from: Q */
    private final Rect f19583Q;

    /* JADX INFO: renamed from: R */
    private final ValueAnimator f19584R;

    /* JADX INFO: renamed from: S */
    private Rect f19585S;

    /* JADX INFO: renamed from: T */
    private AbstractC4937u f19586T;

    /* JADX INFO: renamed from: U */
    private boolean f19587U;

    /* JADX INFO: renamed from: V */
    private Rect f19588V;

    /* JADX INFO: renamed from: W */
    private EnumC6731v f19589W;

    /* JADX INFO: renamed from: a0 */
    private boolean f19590a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f19591b0;

    /* JADX INFO: renamed from: c0 */
    private Runnable f19592c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f19593d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f19594e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f19595f0;

    /* JADX INFO: renamed from: g0 */
    private String f19596g0;

    /* JADX INFO: renamed from: h0 */
    private Drawable f19597h0;

    /* JADX INFO: renamed from: i0 */
    private int f19598i0;

    /* JADX INFO: renamed from: j0 */
    private boolean f19599j0;

    /* JADX INFO: renamed from: k0 */
    private int f19600k0;

    /* JADX INFO: renamed from: l0 */
    private List f19601l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f19602m0;

    /* JADX INFO: renamed from: n0 */
    private boolean f19603n0;

    /* JADX INFO: renamed from: o0 */
    private int f19604o0;

    /* JADX INFO: renamed from: p0 */
    private View f19605p0;

    /* JADX INFO: renamed from: q0 */
    private ReadableMap f19606q0;

    /* JADX INFO: renamed from: r0 */
    private int f19607r0;

    /* JADX INFO: renamed from: s0 */
    private int f19608s0;

    /* JADX INFO: renamed from: t0 */
    private InterfaceC4830W f19609t0;

    /* JADX INFO: renamed from: u0 */
    private C4930n.g f19610u0;

    /* JADX INFO: renamed from: v0 */
    private EnumC4800A f19611v0;

    /* JADX INFO: renamed from: w0 */
    private long f19612w0;

    /* JADX INFO: renamed from: x0 */
    private int f19613x0;

    /* JADX INFO: renamed from: y0 */
    private C4922f f19614y0;

    /* JADX INFO: renamed from: z0 */
    private int f19615z0;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float f19616a;

        a(float f10) {
            this.f19616a = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroupOnHierarchyChangeListenerC4926j.this.f19592c0 = null;
            int i10 = (int) (-Math.signum(this.f19616a));
            if (ViewGroupOnHierarchyChangeListenerC4926j.this.f19599j0) {
                i10 = 0;
            }
            ViewGroupOnHierarchyChangeListenerC4926j.this.m21485x0(i10);
            ViewGroupOnHierarchyChangeListenerC4926j.this.m21461I0(0, i10);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private boolean f19618a = false;

        /* JADX INFO: renamed from: b */
        private int f19619b = 0;

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewGroupOnHierarchyChangeListenerC4926j.this.f19587U) {
                ViewGroupOnHierarchyChangeListenerC4926j.this.f19587U = false;
                this.f19619b = 0;
                ViewGroupOnHierarchyChangeListenerC4926j.this.postOnAnimationDelayed(this, 20L);
                return;
            }
            C4930n.m21583v(ViewGroupOnHierarchyChangeListenerC4926j.this);
            int i10 = this.f19619b + 1;
            this.f19619b = i10;
            if (i10 >= 3) {
                ViewGroupOnHierarchyChangeListenerC4926j.this.f19592c0 = null;
                if (ViewGroupOnHierarchyChangeListenerC4926j.this.f19595f0) {
                    C4930n.m21572j(ViewGroupOnHierarchyChangeListenerC4926j.this);
                }
                C4930n.m21578p(ViewGroupOnHierarchyChangeListenerC4926j.this);
                ViewGroupOnHierarchyChangeListenerC4926j.this.m21483u0();
                return;
            }
            if (ViewGroupOnHierarchyChangeListenerC4926j.this.f19591b0 && !this.f19618a) {
                this.f19618a = true;
                ViewGroupOnHierarchyChangeListenerC4926j.this.m21485x0(0);
            }
            ViewGroupOnHierarchyChangeListenerC4926j.this.postOnAnimationDelayed(this, 20L);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19621a;

        static {
            int[] iArr = new int[EnumC6731v.values().length];
            f19621a = iArr;
            try {
                iArr[EnumC6731v.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19621a[EnumC6731v.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19621a[EnumC6731v.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ViewGroupOnHierarchyChangeListenerC4926j(Context context, InterfaceC4917a interfaceC4917a) {
        super(context);
        this.f19580N = new C4923g();
        this.f19582P = new C4933q();
        this.f19583Q = new Rect();
        this.f19584R = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        this.f19579C0 = true;
        this.f19581O = m21489E0();
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        AbstractC1618W.m6104i0(this, new C4928l());
        m21462J0();
    }

    /* JADX INFO: renamed from: C0 */
    private int m21457C0(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f19604o0);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    /* JADX INFO: renamed from: D0 */
    private int m21458D0() {
        View view = this.f19605p0;
        return Math.max(0, (view == null ? 0 : view.getHeight()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    /* JADX INFO: renamed from: F0 */
    private int m21459F0(View view) {
        view.getDrawingRect(this.f19583Q);
        offsetDescendantRectToMyCoords(view, this.f19583Q);
        return m14691t(this.f19583Q);
    }

    /* JADX INFO: renamed from: G0 */
    private int m21460G0() {
        int i10 = this.f19600k0;
        return i10 != 0 ? i10 : getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public void m21461I0(int i10, int i11) {
        if (this.f19592c0 != null) {
            return;
        }
        if (this.f19595f0) {
            m21484v0();
            C4930n.m21571i(this, i10, i11);
        }
        this.f19587U = false;
        b bVar = new b();
        this.f19592c0 = bVar;
        postOnAnimationDelayed(bVar, 20L);
    }

    /* JADX INFO: renamed from: J0 */
    private void m21462J0() {
        this.f19585S = new Rect();
        this.f19586T = null;
        this.f19587U = false;
        this.f19588V = null;
        this.f19589W = C1212b.m4562u() ? EnumC6731v.VISIBLE : EnumC6731v.SCROLL;
        this.f19590a0 = false;
        this.f19591b0 = false;
        this.f19592c0 = null;
        this.f19593d0 = false;
        this.f19594e0 = true;
        this.f19595f0 = false;
        this.f19596g0 = null;
        this.f19597h0 = null;
        this.f19598i0 = 0;
        this.f19599j0 = false;
        this.f19600k0 = 0;
        this.f19601l0 = null;
        this.f19602m0 = true;
        this.f19603n0 = true;
        this.f19604o0 = 0;
        this.f19605p0 = null;
        this.f19606q0 = null;
        this.f19607r0 = -1;
        this.f19608s0 = -1;
        this.f19609t0 = null;
        this.f19610u0 = new C4930n.g();
        this.f19611v0 = EnumC4800A.AUTO;
        this.f19612w0 = 0L;
        this.f19613x0 = 0;
        this.f19614y0 = null;
        this.f19615z0 = 0;
        this.f19577A0 = 0;
        this.f19578B0 = false;
        this.f19579C0 = true;
    }

    /* JADX INFO: renamed from: K0 */
    private boolean m21463K0() {
        View viewM21486y0 = m21486y0();
        return (viewM21486y0 == null || viewM21486y0.getWidth() == 0 || viewM21486y0.getHeight() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: L0 */
    private boolean m21464L0() {
        return false;
    }

    /* JADX INFO: renamed from: M0 */
    private int m21465M0(int i10) {
        return getFlingAnimator() == this.f19584R ? C4930n.m21581s(this, 0, i10, 0, m21458D0()).y : C4930n.m21576n(this, getScrollY(), getReactScrollViewScrollState().m21591d().y, i10) + m21488B0(i10);
    }

    /* JADX INFO: renamed from: N0 */
    private void m21466N0(int i10) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f19581O;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = this.f19581O.getCurrY();
        boolean zComputeScrollOffset = this.f19581O.computeScrollOffset();
        this.f19581O.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(getScrollX(), i10 + (this.f19581O.getCurrY() - currY));
            return;
        }
        this.f19581O.fling(getScrollX(), i10, 0, (int) (this.f19581O.getCurrVelocity() * Math.signum(this.f19581O.getFinalY() - this.f19581O.getStartY())), 0, 0, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: Y */
    private void m21467Y(View view) {
        View view2 = null;
        for (View view3 = view; view3 != null && view3 != this; view3 = (View) view3.getParent()) {
            if (view3 instanceof ViewGroupOnHierarchyChangeListenerC4926j) {
                view2 = view3;
            }
        }
        if (view2 != null) {
            view = view2;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iM14691t = m14691t(rect);
        if (iM14691t != 0) {
            scrollBy(0, iM14691t);
        }
    }

    /* JADX INFO: renamed from: Z0 */
    private void m21468Z0(int i10, int i11) {
        if (m21463K0()) {
            this.f19607r0 = -1;
            this.f19608s0 = -1;
        } else {
            this.f19607r0 = i10;
            this.f19608s0 = i11;
        }
    }

    /* JADX INFO: renamed from: o1 */
    private void m21476o1(int i10) {
        double dM21460G0 = m21460G0();
        double dM21576n = C4930n.m21576n(this, getScrollY(), getReactScrollViewScrollState().m21591d().y, i10);
        double dM21465M0 = m21465M0(i10);
        double d10 = dM21576n / dM21460G0;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(dM21465M0 / dM21460G0);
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
        double d11 = ((double) iRound) * dM21460G0;
        if (d11 != dM21576n) {
            this.f19587U = true;
            mo21453d(getScrollX(), (int) d11);
        }
    }

    /* JADX INFO: renamed from: q1 */
    private void m21479q1(int i10, int i11) {
        getReactScrollViewScrollState().m21604q(i10);
        getReactScrollViewScrollState().m21603p(i11);
        C4930n.m21574l(this);
    }

    /* JADX INFO: renamed from: s0 */
    private void m21481s0() {
        Runnable runnable = this.f19592c0;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f19592c0 = null;
            getFlingAnimator().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public void m21483u0() {
        if (m21464L0()) {
            AbstractC6007a.m25537c(null);
            AbstractC6007a.m25537c(this.f19596g0);
            throw null;
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m21484v0() {
        if (m21464L0()) {
            AbstractC6007a.m25537c(null);
            AbstractC6007a.m25537c(this.f19596g0);
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX INFO: renamed from: x0 */
    public void m21485x0(int i10) {
        int iFloor;
        int iMin;
        int iIntValue;
        int top;
        int top2;
        int height;
        int scrollY;
        OverScroller overScroller;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f19600k0 == 0 && this.f19601l0 == null && this.f19604o0 == 0) {
            m21476o1(i10);
            return;
        }
        boolean z10 = getFlingAnimator() != this.f19584R;
        int iM21458D0 = m21458D0();
        int iM21465M0 = m21465M0(i10);
        if (this.f19599j0) {
            iM21465M0 = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.f19601l0;
        int i11 = 2;
        if (list != null) {
            iIntValue = ((Integer) list.get(0)).intValue();
            List list2 = this.f19601l0;
            iM21458D0 = ((Integer) list2.get(list2.size() - 1)).intValue();
            iMin = iM21458D0;
            iFloor = 0;
            for (int i12 = 0; i12 < this.f19601l0.size(); i12++) {
                int iIntValue2 = ((Integer) this.f19601l0.get(i12)).intValue();
                if (iIntValue2 <= iM21465M0 && iM21465M0 - iIntValue2 < iM21465M0 - iFloor) {
                    iFloor = iIntValue2;
                }
                if (iIntValue2 >= iM21465M0 && iIntValue2 - iM21465M0 < iMin - iM21465M0) {
                    iMin = iIntValue2;
                }
            }
        } else {
            int i13 = this.f19604o0;
            if (i13 != 0) {
                int i14 = this.f19600k0;
                if (i14 > 0) {
                    double d10 = ((double) iM21465M0) / ((double) i14);
                    double dFloor = Math.floor(d10);
                    int i15 = this.f19600k0;
                    int iMax = Math.max(m21457C0(i13, (int) (dFloor * ((double) i15)), i15, height2), 0);
                    int i16 = this.f19604o0;
                    double dCeil = Math.ceil(d10);
                    int i17 = this.f19600k0;
                    iMin = Math.min(m21457C0(i16, (int) (dCeil * ((double) i17)), i17, height2), iM21458D0);
                    iFloor = iMax;
                } else {
                    ViewGroup viewGroup = (ViewGroup) m21486y0();
                    int iMin2 = iM21458D0;
                    int i18 = iMin2;
                    int i19 = 0;
                    int i20 = 0;
                    int iMax2 = 0;
                    while (i19 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i19);
                        int i21 = this.f19604o0;
                        if (i21 != 1) {
                            if (i21 == i11) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else {
                                if (i21 != 3) {
                                    throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f19604o0);
                                }
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            i11 = i11;
                            top = childAt.getTop();
                        }
                        if (top <= iM21465M0 && iM21465M0 - top < iM21465M0 - i20) {
                            i20 = top;
                        }
                        if (top >= iM21465M0 && top - iM21465M0 < i18 - iM21465M0) {
                            i18 = top;
                        }
                        iMin2 = Math.min(iMin2, top);
                        iMax2 = Math.max(iMax2, top);
                        i19++;
                        i11 = i11;
                    }
                    iFloor = Math.max(i20, iMin2);
                    iMin = Math.min(i18, iMax2);
                }
                iIntValue = 0;
            } else {
                double dM21460G0 = m21460G0();
                double d11 = ((double) iM21465M0) / dM21460G0;
                iFloor = (int) (Math.floor(d11) * dM21460G0);
                iMin = Math.min((int) (Math.ceil(d11) * dM21460G0), iM21458D0);
            }
            iIntValue = 0;
        }
        int i22 = iM21465M0 - iFloor;
        int i23 = iMin - iM21465M0;
        int i24 = Math.abs(i22) < Math.abs(i23) ? iFloor : iMin;
        if (this.f19603n0 || iM21465M0 < iM21458D0) {
            if (!this.f19602m0 && iM21465M0 <= iIntValue) {
                if (getScrollY() <= iIntValue) {
                    iIntValue = iM21465M0;
                }
                scrollY = i10;
            } else if (i10 > 0) {
                scrollY = !z10 ? i10 + ((int) (((double) i23) * 10.0d)) : i10;
                iIntValue = iMin;
            } else if (i10 < 0) {
                scrollY = !z10 ? i10 - ((int) (((double) i22) * 10.0d)) : i10;
                iIntValue = iFloor;
            } else {
                scrollY = i10;
                iIntValue = i24;
            }
        } else if (getScrollY() >= iM21458D0) {
            iIntValue = iM21465M0;
            scrollY = i10;
        } else {
            scrollY = i10;
            iIntValue = iM21458D0;
        }
        int iMin3 = Math.min(Math.max(0, iIntValue), iM21458D0);
        if (z10 || (overScroller = this.f19581O) == null) {
            mo21453d(getScrollX(), iMin3);
            return;
        }
        this.f19587U = true;
        int scrollX = getScrollX();
        int scrollY2 = getScrollY();
        if (scrollY == 0) {
            scrollY = iMin3 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY2, 0, scrollY, 0, 0, iMin3, iMin3, 0, (iMin3 == 0 || iMin3 == iM21458D0) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: y0 */
    private View m21486y0() {
        return getChildAt(0);
    }

    @Override // androidx.core.widget.NestedScrollView
    /* JADX INFO: renamed from: A */
    public boolean mo14678A(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f19594e0 || !(keyCode == 19 || keyCode == 20)) {
            return super.mo14678A(keyEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: A0 */
    public int m21487A0() {
        return this.f19615z0;
    }

    /* JADX INFO: renamed from: B0 */
    public int m21488B0(int i10) {
        return C4930n.m21581s(this, 0, i10, 0, m21458D0()).y;
    }

    @Override // androidx.core.widget.NestedScrollView
    /* JADX INFO: renamed from: C */
    public void mo14679C(int i10) {
        int iM21482t0 = m21482t0(i10);
        if (this.f19591b0) {
            m21485x0(iM21482t0);
        } else if (this.f19581O != null) {
            this.f19581O.fling(getScrollX(), getScrollY(), 0, iM21482t0, 0, 0, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            AbstractC1618W.m6086Z(this);
        } else {
            super.mo14679C(iM21482t0);
        }
        m21461I0(0, iM21482t0);
    }

    /* JADX INFO: renamed from: E0 */
    protected OverScroller m21489E0() {
        if (!f19576E0) {
            f19576E0 = true;
            try {
                Field declaredField = NestedScrollView.class.getDeclaredField("d");
                f19575D0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                AbstractC1026a.m3944F("ReactNative", "Failed to get mScroller field for NestedScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f19575D0;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    AbstractC1026a.m3944F("ReactNative", "Failed to cast mScroller field in NestedScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from NestedScrollView!", e10);
            }
        }
        return overScroller;
    }

    /* JADX INFO: renamed from: H0 */
    protected void m21490H0(MotionEvent motionEvent) {
        if (!C1212b.m4531F()) {
            C6469q.m27514b(this, motionEvent);
        }
        C4930n.m21566d(this);
        this.f19590a0 = true;
        this.f19578B0 = false;
        m21484v0();
        getFlingAnimator().cancel();
    }

    /* JADX INFO: renamed from: O0 */
    void m21491O0() {
        m21462J0();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        m21480r1();
    }

    /* JADX INFO: renamed from: P0 */
    protected void m21492P0(View view, View view2) {
        super.requestChildFocus(view, view2);
    }

    /* JADX INFO: renamed from: Q0 */
    public void m21493Q0(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.f19606q0;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.f19606q0 = readableMap;
            if (readableMap != null) {
                scrollTo((int) C4878z.m21280h(readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d), (int) C4878z.m21280h(readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public void m21494R0(float f10) {
        getReactScrollViewScrollState().m21599l(f10);
        OverScroller overScroller = this.f19581O;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m21495S0(boolean z10) {
        this.f19599j0 = z10;
    }

    /* JADX INFO: renamed from: T0 */
    public void m21496T0(int i10) {
        if (i10 != this.f19598i0) {
            this.f19598i0 = i10;
            this.f19597h0 = new ColorDrawable(this.f19598i0);
        }
    }

    /* JADX INFO: renamed from: U0 */
    public void m21497U0(int i10) {
        this.f19577A0 = i10;
        invalidate();
    }

    /* JADX INFO: renamed from: V0 */
    public void m21498V0(int i10) {
        this.f19615z0 = i10;
        invalidate();
    }

    /* JADX INFO: renamed from: W0 */
    public void m21499W0(C4922f.a aVar) {
        C4922f c4922f;
        if (aVar != null && this.f19614y0 == null) {
            C4922f c4922f2 = new C4922f(this, false);
            this.f19614y0 = c4922f2;
            c4922f2.m21404f();
        } else if (aVar == null && (c4922f = this.f19614y0) != null) {
            c4922f.m21405g();
            this.f19614y0 = null;
        }
        C4922f c4922f3 = this.f19614y0;
        if (c4922f3 != null) {
            c4922f3.m21403e(aVar);
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m21500X0(String str) {
        if (str == null) {
            this.f19589W = EnumC6731v.SCROLL;
        } else {
            EnumC6731v enumC6731vM29539b = EnumC6731v.m29539b(str);
            if (enumC6731vM29539b == null) {
                enumC6731vM29539b = C1212b.m4562u() ? EnumC6731v.VISIBLE : EnumC6731v.SCROLL;
            }
            this.f19589W = enumC6731vM29539b;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: Y0 */
    public void m21501Y0(boolean z10) {
        this.f19591b0 = z10;
    }

    @Override // com.facebook.react.views.scroll.C4930n.a
    /* JADX INFO: renamed from: a */
    public void mo21451a(int i10, int i11) {
        this.f19584R.cancel();
        int iM21575m = C4930n.m21575m(getContext());
        this.f19584R.setDuration(iM21575m).setIntValues(i10, i11);
        this.f19584R.start();
        if (this.f19595f0) {
            C4930n.m21571i(this, 0, iM21575m > 0 ? (i11 - i10) / iM21575m : 0);
            C4930n.m21563a(this);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public void m21502a1(EnumC4800A enumC4800A) {
        this.f19611v0 = enumC4800A;
    }

    @Override // com.facebook.react.views.scroll.C4930n.d
    /* JADX INFO: renamed from: b */
    public void mo21452b(int i10, int i11) {
        scrollTo(i10, i11);
        m21466N0(i11);
    }

    /* JADX INFO: renamed from: b1 */
    public void m21503b1(boolean z10) {
        if (C1212b.m4546e()) {
            return;
        }
        if (z10 && this.f19588V == null) {
            this.f19588V = new Rect();
        }
        this.f19593d0 = z10;
        m21516p1();
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: c */
    public void mo20990c(Set set) {
        if (this.f19593d0) {
            C9295a.m39818b(0L, "ReactNestedScrollView.updateClippingRect");
            try {
                AbstractC6007a.m25537c(this.f19588V);
                C4806E.m20992a(this, this.f19588V);
                KeyEvent.Callback callbackM21486y0 = m21486y0();
                if (callbackM21486y0 instanceof InterfaceC4805D) {
                    ((InterfaceC4805D) callbackM21486y0).mo20990c(set);
                }
            } finally {
                C9295a.m39822f(0L);
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    public void m21504c1(int i10, int i11, boolean z10) {
        int childCount = getChildCount();
        AbstractC6007a.m25536b(childCount <= 1, "React Native NestedScrollView should not have more than one child, it should have exactly 1 child; a content View");
        if (childCount > 0) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).setTranslationY(i10);
            }
            setPadding(0, 0, 0, i10 + i11);
        }
        if (z10) {
            m21479q1(i10, i11);
        }
        m21503b1(this.f19593d0);
    }

    @Override // com.facebook.react.views.scroll.C4930n.d
    /* JADX INFO: renamed from: d */
    public void mo21453d(int i10, int i11) {
        C4930n.m21582u(this, i10, i11);
        m21468Z0(i10, i11);
    }

    /* JADX INFO: renamed from: d1 */
    public void m21505d1(boolean z10) {
        this.f19594e0 = z10;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (!this.f19594e0 || !EnumC4800A.m20950c(this.f19611v0)) {
            return false;
        }
        if (motionEvent.getActionMasked() == 8) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                m21484v0();
                boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                if (!zDispatchGenericMotionEvent || (!this.f19591b0 && this.f19600k0 == 0 && this.f19601l0 == null && this.f19604o0 == 0)) {
                    m21461I0(0, 0);
                    return zDispatchGenericMotionEvent;
                }
                Runnable runnable = this.f19592c0;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.f19592c0 = null;
                }
                a aVar = new a(axisValue);
                this.f19592c0 = aVar;
                postOnAnimationDelayed(aVar, 20L);
                return zDispatchGenericMotionEvent;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f19598i0 != 0) {
            View viewM21486y0 = m21486y0();
            if (this.f19597h0 != null && viewM21486y0 != null && viewM21486y0.getBottom() < getHeight()) {
                this.f19597h0.setBounds(0, viewM21486y0.getBottom(), getWidth(), getHeight());
                this.f19597h0.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4924h
    /* JADX INFO: renamed from: e */
    public boolean mo21412e(View view) {
        int iM21459F0 = m21459F0(view);
        view.getDrawingRect(this.f19583Q);
        return iM21459F0 != 0 && Math.abs(iM21459F0) < this.f19583Q.width();
    }

    /* JADX INFO: renamed from: e1 */
    public void m21506e1(int i10) {
        this.f19613x0 = i10;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4809H
    /* JADX INFO: renamed from: f */
    public void mo20994f(int i10, int i11, int i12, int i13) {
        this.f19585S.set(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: f1 */
    public void m21507f1(String str) {
        this.f19596g0 = str;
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
        rect.set((Rect) AbstractC6007a.m25537c(this.f19588V));
    }

    /* JADX INFO: renamed from: g1 */
    public void m21508g1(boolean z10) {
        this.f19579C0 = z10;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected float getBottomFadingEdgeStrength() {
        return this.f19577A0 / Math.max(this.f19615z0, this.f19577A0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    @Override // com.facebook.react.views.scroll.C4930n.a
    public ValueAnimator getFlingAnimator() {
        return this.f19584R;
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public long getLastScrollDispatchTime() {
        return this.f19612w0;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4808G
    public String getOverflow() {
        int i10 = c.f19621a[this.f19589W.ordinal()];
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
        return this.f19585S;
    }

    @Override // com.facebook.react.views.scroll.C4930n.c
    public C4930n.g getReactScrollViewScrollState() {
        return this.f19610u0;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    public boolean getRemoveClippedSubviews() {
        return this.f19593d0;
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4924h
    public boolean getScrollEnabled() {
        return this.f19594e0;
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public int getScrollEventThrottle() {
        return this.f19613x0;
    }

    @Override // com.facebook.react.views.scroll.C4930n.e
    public InterfaceC4830W getStateWrapper() {
        return this.f19609t0;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected float getTopFadingEdgeStrength() {
        return this.f19615z0 / Math.max(this.f19615z0, this.f19577A0);
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4935s
    public AbstractC4937u getVirtualViewContainerState() {
        if (this.f19586T == null) {
            this.f19586T = AbstractC4937u.m21622a(this);
        }
        return this.f19586T;
    }

    /* JADX INFO: renamed from: h1 */
    public void m21509h1(boolean z10) {
        this.f19595f0 = z10;
    }

    /* JADX INFO: renamed from: i1 */
    public void m21510i1(int i10) {
        this.f19600k0 = i10;
    }

    /* JADX INFO: renamed from: j1 */
    public void m21511j1(List list) {
        this.f19601l0 = list;
    }

    /* JADX INFO: renamed from: k1 */
    public void m21512k1(int i10) {
        this.f19604o0 = i10;
    }

    /* JADX INFO: renamed from: l1 */
    public void m21513l1(boolean z10) {
        this.f19603n0 = z10;
    }

    /* JADX INFO: renamed from: m1 */
    public void m21514m1(boolean z10) {
        this.f19602m0 = z10;
    }

    /* JADX INFO: renamed from: n1 */
    public void m21515n1(InterfaceC4830W interfaceC4830W) {
        this.f19609t0 = interfaceC4830W;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19593d0) {
            m21516p1();
        }
        C4922f c4922f = this.f19614y0;
        if (c4922f != null) {
            c4922f.m21404f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f19605p0 = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f19605p0;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
            this.f19605p0 = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4922f c4922f = this.f19614y0;
        if (c4922f != null) {
            c4922f.m21405g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f19589W != EnumC6731v.VISIBLE) {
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

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f19594e0) {
            return false;
        }
        if (!EnumC4800A.m20950c(this.f19611v0)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                m21490H0(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            AbstractC1026a.m3945G("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (m21463K0()) {
            int scrollX = this.f19607r0;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f19608s0;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        C4930n.m21565c(this);
        AbstractC4937u abstractC4937u = this.f19586T;
        if (abstractC4937u != null) {
            abstractC4937u.m21634m();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f19605p0 == null) {
            return;
        }
        if (isShown() && m21463K0()) {
            int scrollY = getScrollY();
            int iM21458D0 = m21458D0();
            if (scrollY > iM21458D0) {
                scrollTo(getScrollX(), iM21458D0);
            }
        }
        C4930n.m21564b(this);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        C4877y.m21277a(i10, i11);
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int iM21458D0;
        OverScroller overScroller = this.f19581O;
        if (overScroller != null && this.f19605p0 != null && !overScroller.isFinished() && this.f19581O.getCurrY() != this.f19581O.getFinalY() && i11 >= (iM21458D0 = m21458D0())) {
            this.f19581O.abortAnimation();
            i11 = iM21458D0;
        }
        if (C1212b.m4531F() && z11 && !this.f19578B0) {
            C4930n.m21568f(this, 0.0f, 0.0f);
            this.f19578B0 = true;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        C9295a.m39818b(0L, "ReactNestedScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f19587U = true;
            if (this.f19580N.m21411c(i10, i11)) {
                if (this.f19593d0) {
                    m21516p1();
                }
                C4930n.m21584x(this, this.f19580N.m21409a(), this.f19580N.m21410b());
                AbstractC4937u abstractC4937u = this.f19586T;
                if (abstractC4937u != null) {
                    abstractC4937u.m21634m();
                }
            }
        } finally {
            C9295a.m39822f(0L);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f19593d0) {
            m21516p1();
        }
        AbstractC4937u abstractC4937u = this.f19586T;
        if (abstractC4937u != null) {
            abstractC4937u.m21634m();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19594e0 || !EnumC4800A.m20949b(this.f19611v0)) {
            return false;
        }
        this.f19582P.m21616a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f19590a0) {
            C4930n.m21583v(this);
            float fM21617b = this.f19582P.m21617b();
            float fM21618c = this.f19582P.m21618c();
            C4930n.m21567e(this, fM21617b, fM21618c);
            if (!C1212b.m4531F()) {
                C6469q.m27513a(this, motionEvent);
            }
            this.f19590a0 = false;
            m21461I0(Math.round(fM21617b), Math.round(fM21618c));
        }
        if (actionMasked == 0) {
            m21481s0();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p1 */
    public void m21516p1() {
        mo20990c(null);
    }

    /* JADX INFO: renamed from: r0 */
    public void m21517r0() {
        OverScroller overScroller = this.f19581O;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f19581O.abortAnimation();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && this.f19579C0) {
            m21467Y(view2);
        }
        m21492P0(view, view2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        if (this.f19579C0) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        super.scrollTo(i10, i11);
        C4930n.m21583v(this);
        m21468Z0(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public void setLastScrollDispatchTime(long j10) {
        this.f19612w0 = j10;
    }

    @Override // com.facebook.react.views.scroll.C4930n.c
    public void setReactScrollViewScrollState(C4930n.g gVar) {
        this.f19610u0 = gVar;
        if (C1212b.m4563v() || C1212b.m4538M()) {
            m21504c1(gVar.m21594g(), gVar.m21593f(), false);
            Point pointM21592e = gVar.m21592e();
            scrollTo(pointM21592e.x, pointM21592e.y);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public void m21518w0() {
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: z0 */
    public int m21519z0() {
        return this.f19577A0;
    }

    /* JADX INFO: renamed from: t0 */
    private int m21482t0(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: r1 */
    private void m21480r1() {
    }
}
