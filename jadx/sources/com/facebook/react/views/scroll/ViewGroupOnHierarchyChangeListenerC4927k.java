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
import android.widget.ScrollView;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.bridge.ReadableMap;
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

/* JADX INFO: renamed from: com.facebook.react.views.scroll.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ViewGroupOnHierarchyChangeListenerC4927k extends ScrollView implements InterfaceC4805D, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC4924h, InterfaceC4809H, C4930n.c, C4930n.e, C4930n.a, C4930n.b, C4930n.d, InterfaceC4935s {

    /* JADX INFO: renamed from: T */
    private static Field f19622T = null;

    /* JADX INFO: renamed from: U */
    private static boolean f19623U = false;

    /* JADX INFO: renamed from: A */
    private int f19624A;

    /* JADX INFO: renamed from: B */
    private List f19625B;

    /* JADX INFO: renamed from: C */
    private boolean f19626C;

    /* JADX INFO: renamed from: D */
    private boolean f19627D;

    /* JADX INFO: renamed from: E */
    private int f19628E;

    /* JADX INFO: renamed from: F */
    private View f19629F;

    /* JADX INFO: renamed from: G */
    private ReadableMap f19630G;

    /* JADX INFO: renamed from: H */
    private int f19631H;

    /* JADX INFO: renamed from: I */
    private int f19632I;

    /* JADX INFO: renamed from: J */
    private InterfaceC4830W f19633J;

    /* JADX INFO: renamed from: K */
    private C4930n.g f19634K;

    /* JADX INFO: renamed from: L */
    private EnumC4800A f19635L;

    /* JADX INFO: renamed from: M */
    private long f19636M;

    /* JADX INFO: renamed from: N */
    private int f19637N;

    /* JADX INFO: renamed from: O */
    private C4922f f19638O;

    /* JADX INFO: renamed from: P */
    private int f19639P;

    /* JADX INFO: renamed from: Q */
    private int f19640Q;

    /* JADX INFO: renamed from: R */
    private boolean f19641R;

    /* JADX INFO: renamed from: S */
    private boolean f19642S;

    /* JADX INFO: renamed from: a */
    private final C4923g f19643a;

    /* JADX INFO: renamed from: b */
    private final OverScroller f19644b;

    /* JADX INFO: renamed from: c */
    private final C4933q f19645c;

    /* JADX INFO: renamed from: d */
    private final Rect f19646d;

    /* JADX INFO: renamed from: e */
    private final ValueAnimator f19647e;

    /* JADX INFO: renamed from: f */
    private Rect f19648f;

    /* JADX INFO: renamed from: i */
    private AbstractC4937u f19649i;

    /* JADX INFO: renamed from: n */
    private boolean f19650n;

    /* JADX INFO: renamed from: o */
    private Rect f19651o;

    /* JADX INFO: renamed from: p */
    private EnumC6731v f19652p;

    /* JADX INFO: renamed from: q */
    private boolean f19653q;

    /* JADX INFO: renamed from: r */
    private boolean f19654r;

    /* JADX INFO: renamed from: s */
    private Runnable f19655s;

    /* JADX INFO: renamed from: t */
    private boolean f19656t;

    /* JADX INFO: renamed from: u */
    private boolean f19657u;

    /* JADX INFO: renamed from: v */
    private boolean f19658v;

    /* JADX INFO: renamed from: w */
    private String f19659w;

    /* JADX INFO: renamed from: x */
    private Drawable f19660x;

    /* JADX INFO: renamed from: y */
    private int f19661y;

    /* JADX INFO: renamed from: z */
    private boolean f19662z;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float f19663a;

        a(float f10) {
            this.f19663a = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroupOnHierarchyChangeListenerC4927k.this.f19655s = null;
            int i10 = (int) (-Math.signum(this.f19663a));
            if (ViewGroupOnHierarchyChangeListenerC4927k.this.f19662z) {
                i10 = 0;
            }
            ViewGroupOnHierarchyChangeListenerC4927k.this.m21544w(i10);
            ViewGroupOnHierarchyChangeListenerC4927k.this.m21520B(0, i10);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private boolean f19665a = false;

        /* JADX INFO: renamed from: b */
        private int f19666b = 0;

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewGroupOnHierarchyChangeListenerC4927k.this.f19650n) {
                ViewGroupOnHierarchyChangeListenerC4927k.this.f19650n = false;
                this.f19666b = 0;
                ViewGroupOnHierarchyChangeListenerC4927k.this.postOnAnimationDelayed(this, 20L);
                return;
            }
            C4930n.m21583v(ViewGroupOnHierarchyChangeListenerC4927k.this);
            int i10 = this.f19666b + 1;
            this.f19666b = i10;
            if (i10 >= 3) {
                ViewGroupOnHierarchyChangeListenerC4927k.this.f19655s = null;
                if (ViewGroupOnHierarchyChangeListenerC4927k.this.f19658v) {
                    C4930n.m21572j(ViewGroupOnHierarchyChangeListenerC4927k.this);
                }
                C4930n.m21578p(ViewGroupOnHierarchyChangeListenerC4927k.this);
                ViewGroupOnHierarchyChangeListenerC4927k.this.m21542t();
                return;
            }
            if (ViewGroupOnHierarchyChangeListenerC4927k.this.f19654r && !this.f19665a) {
                this.f19665a = true;
                ViewGroupOnHierarchyChangeListenerC4927k.this.m21544w(0);
            }
            ViewGroupOnHierarchyChangeListenerC4927k.this.postOnAnimationDelayed(this, 20L);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19668a;

        static {
            int[] iArr = new int[EnumC6731v.values().length];
            f19668a = iArr;
            try {
                iArr[EnumC6731v.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19668a[EnumC6731v.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19668a[EnumC6731v.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ViewGroupOnHierarchyChangeListenerC4927k(Context context, InterfaceC4917a interfaceC4917a) {
        super(context);
        this.f19643a = new C4923g();
        this.f19645c = new C4933q();
        this.f19646d = new Rect();
        this.f19647e = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        this.f19642S = true;
        this.f19644b = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        AbstractC1618W.m6104i0(this, new C4928l());
        m21521C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m21520B(int i10, int i11) {
        if (this.f19655s != null) {
            return;
        }
        if (this.f19658v) {
            m21543u();
            C4930n.m21571i(this, i10, i11);
        }
        this.f19650n = false;
        b bVar = new b();
        this.f19655s = bVar;
        postOnAnimationDelayed(bVar, 20L);
    }

    /* JADX INFO: renamed from: C */
    private void m21521C() {
        this.f19648f = new Rect();
        this.f19649i = null;
        this.f19650n = false;
        this.f19651o = null;
        this.f19652p = C1212b.m4562u() ? EnumC6731v.VISIBLE : EnumC6731v.SCROLL;
        this.f19653q = false;
        this.f19654r = false;
        this.f19655s = null;
        this.f19656t = false;
        this.f19657u = true;
        this.f19658v = false;
        this.f19659w = null;
        this.f19660x = null;
        this.f19661y = 0;
        this.f19662z = false;
        this.f19624A = 0;
        this.f19625B = null;
        this.f19626C = true;
        this.f19627D = true;
        this.f19628E = 0;
        this.f19629F = null;
        this.f19630G = null;
        this.f19631H = -1;
        this.f19632I = -1;
        this.f19633J = null;
        this.f19634K = new C4930n.g();
        this.f19635L = EnumC4800A.AUTO;
        this.f19636M = 0L;
        this.f19637N = 0;
        this.f19638O = null;
        this.f19639P = 0;
        this.f19640Q = 0;
        this.f19641R = false;
        this.f19642S = true;
    }

    /* JADX INFO: renamed from: D */
    private boolean m21522D() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    private boolean m21523E() {
        return false;
    }

    /* JADX INFO: renamed from: F */
    private int m21524F(int i10) {
        return getFlingAnimator() == this.f19647e ? C4930n.m21581s(this, 0, i10, 0, getMaxScrollY()).y : C4930n.m21576n(this, getScrollY(), getReactScrollViewScrollState().m21591d().y, i10) + m21555x(i10);
    }

    /* JADX INFO: renamed from: G */
    private void m21525G(int i10) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f19644b;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = this.f19644b.getCurrY();
        boolean zComputeScrollOffset = this.f19644b.computeScrollOffset();
        this.f19644b.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(getScrollX(), i10 + (this.f19644b.getCurrY() - currY));
            return;
        }
        this.f19644b.fling(getScrollX(), i10, 0, (int) (this.f19644b.getCurrVelocity() * Math.signum(this.f19644b.getFinalY() - this.f19644b.getStartY())), 0, 0, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: J */
    private void m21526J(View view) {
        View view2 = null;
        for (View view3 = view; view3 != null && view3 != this; view3 = (View) view3.getParent()) {
            if (view3 instanceof ViewGroupOnHierarchyChangeListenerC4927k) {
                view2 = view3;
            }
        }
        if (view2 != null) {
            view = view2;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    /* JADX INFO: renamed from: L */
    private void m21527L(int i10, int i11) {
        if (m21522D()) {
            this.f19631H = -1;
            this.f19632I = -1;
        } else {
            this.f19631H = i10;
            this.f19632I = i11;
        }
    }

    /* JADX INFO: renamed from: N */
    private void m21528N(int i10) {
        double snapInterval = getSnapInterval();
        double dM21576n = C4930n.m21576n(this, getScrollY(), getReactScrollViewScrollState().m21591d().y, i10);
        double dM21524F = m21524F(i10);
        double d10 = dM21576n / snapInterval;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(dM21524F / snapInterval);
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
            this.f19650n = true;
            mo21453d(getScrollX(), (int) d11);
        }
    }

    /* JADX INFO: renamed from: P */
    private void m21529P(int i10, int i11) {
        getReactScrollViewScrollState().m21604q(i10);
        getReactScrollViewScrollState().m21603p(i11);
        C4930n.m21574l(this);
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private int getMaxScrollY() {
        View view = this.f19629F;
        return Math.max(0, (view == null ? 0 : view.getHeight()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private int getSnapInterval() {
        int i10 = this.f19624A;
        return i10 != 0 ? i10 : getHeight();
    }

    /* JADX INFO: renamed from: r */
    private void m21540r() {
        Runnable runnable = this.f19655s;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f19655s = null;
            getFlingAnimator().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m21542t() {
        if (m21523E()) {
            AbstractC6007a.m25537c(null);
            AbstractC6007a.m25537c(this.f19659w);
            throw null;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m21543u() {
        if (m21523E()) {
            AbstractC6007a.m25537c(null);
            AbstractC6007a.m25537c(this.f19659w);
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX INFO: renamed from: w */
    public void m21544w(int i10) {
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
        if (this.f19624A == 0 && this.f19625B == null && this.f19628E == 0) {
            m21528N(i10);
            return;
        }
        boolean z10 = getFlingAnimator() != this.f19647e;
        int maxScrollY = getMaxScrollY();
        int iM21524F = m21524F(i10);
        if (this.f19662z) {
            iM21524F = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.f19625B;
        int i11 = 2;
        if (list != null) {
            iIntValue = ((Integer) list.get(0)).intValue();
            List list2 = this.f19625B;
            maxScrollY = ((Integer) list2.get(list2.size() - 1)).intValue();
            iMin = maxScrollY;
            iFloor = 0;
            for (int i12 = 0; i12 < this.f19625B.size(); i12++) {
                int iIntValue2 = ((Integer) this.f19625B.get(i12)).intValue();
                if (iIntValue2 <= iM21524F && iM21524F - iIntValue2 < iM21524F - iFloor) {
                    iFloor = iIntValue2;
                }
                if (iIntValue2 >= iM21524F && iIntValue2 - iM21524F < iMin - iM21524F) {
                    iMin = iIntValue2;
                }
            }
        } else {
            int i13 = this.f19628E;
            if (i13 != 0) {
                int i14 = this.f19624A;
                if (i14 > 0) {
                    double d10 = ((double) iM21524F) / ((double) i14);
                    double dFloor = Math.floor(d10);
                    int i15 = this.f19624A;
                    int iMax = Math.max(m21545y(i13, (int) (dFloor * ((double) i15)), i15, height2), 0);
                    int i16 = this.f19628E;
                    double dCeil = Math.ceil(d10);
                    int i17 = this.f19624A;
                    iMin = Math.min(m21545y(i16, (int) (dCeil * ((double) i17)), i17, height2), maxScrollY);
                    iFloor = iMax;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = maxScrollY;
                    int i18 = iMin2;
                    int i19 = 0;
                    int i20 = 0;
                    int iMax2 = 0;
                    while (i19 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i19);
                        int i21 = this.f19628E;
                        if (i21 != 1) {
                            if (i21 == i11) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else {
                                if (i21 != 3) {
                                    throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f19628E);
                                }
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            i11 = i11;
                            top = childAt.getTop();
                        }
                        if (top <= iM21524F && iM21524F - top < iM21524F - i20) {
                            i20 = top;
                        }
                        if (top >= iM21524F && top - iM21524F < i18 - iM21524F) {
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
                double snapInterval = getSnapInterval();
                double d11 = ((double) iM21524F) / snapInterval;
                iFloor = (int) (Math.floor(d11) * snapInterval);
                iMin = Math.min((int) (Math.ceil(d11) * snapInterval), maxScrollY);
            }
            iIntValue = 0;
        }
        int i22 = iM21524F - iFloor;
        int i23 = iMin - iM21524F;
        int i24 = Math.abs(i22) < Math.abs(i23) ? iFloor : iMin;
        if (this.f19627D || iM21524F < maxScrollY) {
            if (!this.f19626C && iM21524F <= iIntValue) {
                if (getScrollY() <= iIntValue) {
                    iIntValue = iM21524F;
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
        } else if (getScrollY() >= maxScrollY) {
            iIntValue = iM21524F;
            scrollY = i10;
        } else {
            scrollY = i10;
            iIntValue = maxScrollY;
        }
        int iMin3 = Math.min(Math.max(0, iIntValue), maxScrollY);
        if (z10 || (overScroller = this.f19644b) == null) {
            mo21453d(getScrollX(), iMin3);
            return;
        }
        this.f19650n = true;
        int scrollX = getScrollX();
        int scrollY2 = getScrollY();
        if (scrollY == 0) {
            scrollY = iMin3 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY2, 0, scrollY, 0, 0, iMin3, iMin3, 0, (iMin3 == 0 || iMin3 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: y */
    private int m21545y(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f19628E);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    /* JADX INFO: renamed from: z */
    private int m21546z(View view) {
        view.getDrawingRect(this.f19646d);
        offsetDescendantRectToMyCoords(view, this.f19646d);
        return computeScrollDeltaToGetChildRectOnScreen(this.f19646d);
    }

    /* JADX INFO: renamed from: A */
    protected void m21547A(MotionEvent motionEvent) {
        if (!C1212b.m4531F()) {
            C6469q.m27514b(this, motionEvent);
        }
        C4930n.m21566d(this);
        this.f19653q = true;
        this.f19641R = false;
        m21543u();
        getFlingAnimator().cancel();
    }

    /* JADX INFO: renamed from: H */
    void m21548H() {
        m21521C();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        m21530Q();
    }

    /* JADX INFO: renamed from: I */
    protected void m21549I(View view, View view2) {
        super.requestChildFocus(view, view2);
    }

    /* JADX INFO: renamed from: K */
    public void m21550K(float f10, int i10) {
        C4834a.m21099u(this, EnumC6718i.values()[i10], Float.isNaN(f10) ? null : new C4874v(C4878z.m21279g(f10), EnumC4875w.POINT));
    }

    /* JADX INFO: renamed from: M */
    public void m21551M(int i10, int i11, boolean z10) {
        int childCount = getChildCount();
        AbstractC6007a.m25536b(childCount <= 1, "React Native ScrollView should not have more than one child, it should have exactly 1 child; a content View");
        if (childCount > 0) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).setTranslationY(i10);
            }
            setPadding(0, 0, 0, i10 + i11);
        }
        if (z10) {
            m21529P(i10, i11);
        }
        setRemoveClippedSubviews(this.f19656t);
    }

    /* JADX INFO: renamed from: O */
    public void m21552O() {
        mo20990c(null);
    }

    @Override // com.facebook.react.views.scroll.C4930n.a
    /* JADX INFO: renamed from: a */
    public void mo21451a(int i10, int i11) {
        this.f19647e.cancel();
        int iM21575m = C4930n.m21575m(getContext());
        this.f19647e.setDuration(iM21575m).setIntValues(i10, i11);
        this.f19647e.start();
        if (this.f19658v) {
            C4930n.m21571i(this, 0, iM21575m > 0 ? (i11 - i10) / iM21575m : 0);
            C4930n.m21563a(this);
        }
    }

    @Override // com.facebook.react.views.scroll.C4930n.d
    /* JADX INFO: renamed from: b */
    public void mo21452b(int i10, int i11) {
        scrollTo(i10, i11);
        m21525G(i11);
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: c */
    public void mo20990c(Set set) {
        if (this.f19656t) {
            C9295a.m39818b(0L, "ReactScrollView.updateClippingRect");
            try {
                AbstractC6007a.m25537c(this.f19651o);
                C4806E.m20992a(this, this.f19651o);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof InterfaceC4805D) {
                    ((InterfaceC4805D) contentView).mo20990c(set);
                }
            } finally {
                C9295a.m39822f(0L);
            }
        }
    }

    @Override // com.facebook.react.views.scroll.C4930n.d
    /* JADX INFO: renamed from: d */
    public void mo21453d(int i10, int i11) {
        C4930n.m21582u(this, i10, i11);
        m21527L(i10, i11);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (!this.f19657u || !EnumC4800A.m20950c(this.f19635L)) {
            return false;
        }
        if (motionEvent.getActionMasked() == 8) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                m21543u();
                boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                if (!zDispatchGenericMotionEvent || (!this.f19654r && this.f19624A == 0 && this.f19625B == null && this.f19628E == 0)) {
                    m21520B(0, 0);
                    return zDispatchGenericMotionEvent;
                }
                Runnable runnable = this.f19655s;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.f19655s = null;
                }
                a aVar = new a(axisValue);
                this.f19655s = aVar;
                postOnAnimationDelayed(aVar, 20L);
                return zDispatchGenericMotionEvent;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f19661y != 0) {
            View contentView = getContentView();
            if (this.f19660x != null && contentView != null && contentView.getBottom() < getHeight()) {
                this.f19660x.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                this.f19660x.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4924h
    /* JADX INFO: renamed from: e */
    public boolean mo21412e(View view) {
        int iM21546z = m21546z(view);
        view.getDrawingRect(this.f19646d);
        return iM21546z != 0 && Math.abs(iM21546z) < this.f19646d.width();
    }

    @Override // android.widget.ScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f19657u || !(keyCode == 19 || keyCode == 20)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4809H
    /* JADX INFO: renamed from: f */
    public void mo20994f(int i10, int i11, int i12, int i13) {
        this.f19648f.set(i10, i11, i12, i13);
    }

    @Override // android.widget.ScrollView
    public void fling(int i10) {
        int iM21541s = m21541s(i10);
        if (this.f19654r) {
            m21544w(iM21541s);
        } else if (this.f19644b != null) {
            this.f19644b.fling(getScrollX(), getScrollY(), 0, iM21541s, 0, 0, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            AbstractC1618W.m6086Z(this);
        } else {
            super.fling(iM21541s);
        }
        m21520B(0, iM21541s);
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
        rect.set((Rect) AbstractC6007a.m25537c(this.f19651o));
    }

    @Override // android.widget.ScrollView, android.view.View
    protected float getBottomFadingEdgeStrength() {
        return this.f19640Q / Math.max(this.f19639P, this.f19640Q);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    public int getFadingEdgeLengthEnd() {
        return this.f19640Q;
    }

    public int getFadingEdgeLengthStart() {
        return this.f19639P;
    }

    @Override // com.facebook.react.views.scroll.C4930n.a
    public ValueAnimator getFlingAnimator() {
        return this.f19647e;
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public long getLastScrollDispatchTime() {
        return this.f19636M;
    }

    protected OverScroller getOverScrollerFromParent() {
        if (!f19623U) {
            f19623U = true;
            try {
                Field declaredField = ScrollView.class.getDeclaredField("mScroller");
                f19622T = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                AbstractC1026a.m3944F("ReactNative", "Failed to get mScroller field for ScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f19622T;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    AbstractC1026a.m3944F("ReactNative", "Failed to cast mScroller field in ScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from ScrollView!", e10);
            }
        }
        return overScroller;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4808G
    public String getOverflow() {
        int i10 = c.f19668a[this.f19652p.ordinal()];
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
        return this.f19648f;
    }

    public EnumC4800A getPointerEvents() {
        return this.f19635L;
    }

    @Override // com.facebook.react.views.scroll.C4930n.c
    public C4930n.g getReactScrollViewScrollState() {
        return this.f19634K;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    public boolean getRemoveClippedSubviews() {
        return this.f19656t;
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4924h
    public boolean getScrollEnabled() {
        return this.f19657u;
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public int getScrollEventThrottle() {
        return this.f19637N;
    }

    @Override // com.facebook.react.views.scroll.C4930n.e
    public InterfaceC4830W getStateWrapper() {
        return this.f19633J;
    }

    @Override // android.widget.ScrollView, android.view.View
    protected float getTopFadingEdgeStrength() {
        return this.f19639P / Math.max(this.f19639P, this.f19640Q);
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4935s
    public AbstractC4937u getVirtualViewContainerState() {
        if (this.f19649i == null) {
            this.f19649i = AbstractC4937u.m21622a(this);
        }
        return this.f19649i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19656t) {
            m21552O();
        }
        C4922f c4922f = this.f19638O;
        if (c4922f != null) {
            c4922f.m21404f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f19629F = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f19629F;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
            this.f19629F = null;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4922f c4922f = this.f19638O;
        if (c4922f != null) {
            c4922f.m21405g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f19652p != EnumC6731v.VISIBLE) {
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

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f19657u) {
            return false;
        }
        if (!EnumC4800A.m20950c(this.f19635L)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                m21547A(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            AbstractC1026a.m3945G("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (m21522D()) {
            int scrollX = this.f19631H;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f19632I;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        C4930n.m21565c(this);
        AbstractC4937u abstractC4937u = this.f19649i;
        if (abstractC4937u != null) {
            abstractC4937u.m21634m();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f19629F == null) {
            return;
        }
        if (isShown() && m21522D()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        C4930n.m21564b(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        C4877y.m21277a(i10, i11);
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int maxScrollY;
        OverScroller overScroller = this.f19644b;
        if (overScroller != null && this.f19629F != null && !overScroller.isFinished() && this.f19644b.getCurrY() != this.f19644b.getFinalY() && i11 >= (maxScrollY = getMaxScrollY())) {
            this.f19644b.abortAnimation();
            i11 = maxScrollY;
        }
        if (C1212b.m4531F() && z11 && !this.f19641R) {
            C4930n.m21568f(this, 0.0f, 0.0f);
            this.f19641R = true;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        C9295a.m39818b(0L, "ReactScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f19650n = true;
            if (this.f19643a.m21411c(i10, i11)) {
                if (this.f19656t) {
                    m21552O();
                }
                C4930n.m21584x(this, this.f19643a.m21409a(), this.f19643a.m21410b());
                AbstractC4937u abstractC4937u = this.f19649i;
                if (abstractC4937u != null) {
                    abstractC4937u.m21634m();
                }
            }
        } finally {
            C9295a.m39822f(0L);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f19656t) {
            m21552O();
        }
        AbstractC4937u abstractC4937u = this.f19649i;
        if (abstractC4937u != null) {
            abstractC4937u.m21634m();
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19657u || !EnumC4800A.m20949b(this.f19635L)) {
            return false;
        }
        this.f19645c.m21616a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f19653q) {
            C4930n.m21583v(this);
            float fM21617b = this.f19645c.m21617b();
            float fM21618c = this.f19645c.m21618c();
            C4930n.m21567e(this, fM21617b, fM21618c);
            if (!C1212b.m4531F()) {
                C6469q.m27513a(this, motionEvent);
            }
            this.f19653q = false;
            m21520B(Math.round(fM21617b), Math.round(fM21618c));
        }
        if (actionMasked == 0) {
            m21540r();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: q */
    public void m21553q() {
        OverScroller overScroller = this.f19644b;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f19644b.abortAnimation();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && this.f19642S) {
            m21526J(view2);
        }
        m21549I(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        if (this.f19642S) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        super.scrollTo(i10, i11);
        C4930n.m21583v(this);
        m21527L(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        m21550K(f10, EnumC6718i.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C4834a.m21100v(this, str == null ? null : EnumC6720k.m29495b(str));
    }

    public void setContentOffset(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.f19630G;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.f19630G = readableMap;
            if (readableMap != null) {
                scrollTo((int) C4878z.m21280h(readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d), (int) C4878z.m21280h(readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f10) {
        getReactScrollViewScrollState().m21599l(f10);
        OverScroller overScroller = this.f19644b;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    public void setDisableIntervalMomentum(boolean z10) {
        this.f19662z = z10;
    }

    public void setEndFillColor(int i10) {
        if (i10 != this.f19661y) {
            this.f19661y = i10;
            this.f19660x = new ColorDrawable(this.f19661y);
        }
    }

    public void setFadingEdgeLengthEnd(int i10) {
        this.f19640Q = i10;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i10) {
        this.f19639P = i10;
        invalidate();
    }

    @Override // com.facebook.react.views.scroll.C4930n.b
    public void setLastScrollDispatchTime(long j10) {
        this.f19636M = j10;
    }

    public void setMaintainVisibleContentPosition(C4922f.a aVar) {
        C4922f c4922f;
        if (aVar != null && this.f19638O == null) {
            C4922f c4922f2 = new C4922f(this, false);
            this.f19638O = c4922f2;
            c4922f2.m21404f();
        } else if (aVar == null && (c4922f = this.f19638O) != null) {
            c4922f.m21405g();
            this.f19638O = null;
        }
        C4922f c4922f3 = this.f19638O;
        if (c4922f3 != null) {
            c4922f3.m21403e(aVar);
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f19652p = EnumC6731v.SCROLL;
        } else {
            EnumC6731v enumC6731vM29539b = EnumC6731v.m29539b(str);
            if (enumC6731vM29539b == null) {
                enumC6731vM29539b = C1212b.m4562u() ? EnumC6731v.VISIBLE : EnumC6731v.SCROLL;
            }
            this.f19652p = enumC6731vM29539b;
        }
        invalidate();
    }

    public void setPagingEnabled(boolean z10) {
        this.f19654r = z10;
    }

    public void setPointerEvents(EnumC4800A enumC4800A) {
        this.f19635L = enumC4800A;
    }

    @Override // com.facebook.react.views.scroll.C4930n.c
    public void setReactScrollViewScrollState(C4930n.g gVar) {
        this.f19634K = gVar;
        if (C1212b.m4563v() || C1212b.m4538M()) {
            m21551M(gVar.m21594g(), gVar.m21593f(), false);
            Point pointM21592e = gVar.m21592e();
            scrollTo(pointM21592e.x, pointM21592e.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (C1212b.m4546e()) {
            return;
        }
        if (z10 && this.f19651o == null) {
            this.f19651o = new Rect();
        }
        this.f19656t = z10;
        m21552O();
    }

    public void setScrollEnabled(boolean z10) {
        this.f19657u = z10;
    }

    public void setScrollEventThrottle(int i10) {
        this.f19637N = i10;
    }

    public void setScrollPerfTag(String str) {
        this.f19659w = str;
    }

    public void setScrollsChildToFocus(boolean z10) {
        this.f19642S = z10;
    }

    public void setSendMomentumEvents(boolean z10) {
        this.f19658v = z10;
    }

    public void setSnapInterval(int i10) {
        this.f19624A = i10;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f19625B = list;
    }

    public void setSnapToAlignment(int i10) {
        this.f19628E = i10;
    }

    public void setSnapToEnd(boolean z10) {
        this.f19627D = z10;
    }

    public void setSnapToStart(boolean z10) {
        this.f19626C = z10;
    }

    public void setStateWrapper(InterfaceC4830W interfaceC4830W) {
        this.f19633J = interfaceC4830W;
    }

    /* JADX INFO: renamed from: v */
    public void m21554v() {
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: x */
    public int m21555x(int i10) {
        return C4930n.m21581s(this, 0, i10, 0, getMaxScrollY()).y;
    }

    /* JADX INFO: renamed from: s */
    private int m21541s(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: Q */
    private void m21530Q() {
    }
}
