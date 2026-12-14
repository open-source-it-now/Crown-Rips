package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.ScrollingView;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import p156N.AbstractC1583A;
import p156N.AbstractC1618W;
import p156N.C1585B;
import p156N.C1591E;
import p156N.C1601J;
import p156N.C1622a;
import p156N.C1650o;
import p156N.InterfaceC1589D;
import p156N.InterfaceC1652p;
import p168O.AbstractC1761k;
import p168O.C1759i;
import p614y.AbstractC9373a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC1589D, ScrollingView {

    /* JADX INFO: renamed from: K */
    private static final float f14007K = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: L */
    private static final C3562a f14008L = new C3562a();

    /* JADX INFO: renamed from: M */
    private static final int[] f14009M = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    private final int[] f14010A;

    /* JADX INFO: renamed from: B */
    private int f14011B;

    /* JADX INFO: renamed from: C */
    private int f14012C;

    /* JADX INFO: renamed from: D */
    private C3567f f14013D;

    /* JADX INFO: renamed from: E */
    private final C1591E f14014E;

    /* JADX INFO: renamed from: F */
    private final C1585B f14015F;

    /* JADX INFO: renamed from: G */
    private float f14016G;

    /* JADX INFO: renamed from: H */
    private InterfaceC3566e f14017H;

    /* JADX INFO: renamed from: I */
    final C3565d f14018I;

    /* JADX INFO: renamed from: J */
    C1650o f14019J;

    /* JADX INFO: renamed from: a */
    private final float f14020a;

    /* JADX INFO: renamed from: b */
    private long f14021b;

    /* JADX INFO: renamed from: c */
    private final Rect f14022c;

    /* JADX INFO: renamed from: d */
    private OverScroller f14023d;

    /* JADX INFO: renamed from: e */
    public EdgeEffect f14024e;

    /* JADX INFO: renamed from: f */
    public EdgeEffect f14025f;

    /* JADX INFO: renamed from: i */
    C1601J f14026i;

    /* JADX INFO: renamed from: n */
    private int f14027n;

    /* JADX INFO: renamed from: o */
    private boolean f14028o;

    /* JADX INFO: renamed from: p */
    private boolean f14029p;

    /* JADX INFO: renamed from: q */
    private View f14030q;

    /* JADX INFO: renamed from: r */
    private boolean f14031r;

    /* JADX INFO: renamed from: s */
    private VelocityTracker f14032s;

    /* JADX INFO: renamed from: t */
    private boolean f14033t;

    /* JADX INFO: renamed from: u */
    private boolean f14034u;

    /* JADX INFO: renamed from: v */
    private int f14035v;

    /* JADX INFO: renamed from: w */
    private int f14036w;

    /* JADX INFO: renamed from: x */
    private int f14037x;

    /* JADX INFO: renamed from: y */
    private int f14038y;

    /* JADX INFO: renamed from: z */
    private final int[] f14039z;

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3562a extends C1622a {
        C3562a() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: f */
        public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo6222f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AbstractC1761k.m6973a(accessibilityEvent, nestedScrollView.getScrollX());
            AbstractC1761k.m6974b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            int scrollRange;
            super.mo6223g(view, c1759i);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c1759i.m6923p0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c1759i.m6872K0(true);
            if (nestedScrollView.getScrollY() > 0) {
                c1759i.m6901b(C1759i.a.f5809r);
                c1759i.m6901b(C1759i.a.f5776C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c1759i.m6901b(C1759i.a.f5808q);
                c1759i.m6901b(C1759i.a.f5778E);
            }
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: j */
        public boolean mo6226j(View view, int i10, Bundle bundle) {
            if (super.mo6226j(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m14687e0(0, iMax, true);
                    return true;
                }
                if (i10 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m14687e0(0, iMin, true);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3563b {
        /* JADX INFO: renamed from: a */
        static boolean m14695a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C3564c {
        /* JADX INFO: renamed from: a */
        public static void m14696a(View view, float f10) {
            try {
                view.setFrameContentVelocity(f10);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3565d implements InterfaceC1652p {
        C3565d() {
        }

        @Override // p156N.InterfaceC1652p
        /* JADX INFO: renamed from: a */
        public boolean mo6355a(float f10) {
            if (f10 == 0.0f) {
                return false;
            }
            mo6357c();
            NestedScrollView.this.mo14679C((int) f10);
            return true;
        }

        @Override // p156N.InterfaceC1652p
        /* JADX INFO: renamed from: b */
        public float mo6356b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // p156N.InterfaceC1652p
        /* JADX INFO: renamed from: c */
        public void mo6357c() {
            NestedScrollView.this.f14023d.abortAnimation();
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3566e {
        /* JADX INFO: renamed from: a */
        void m14697a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3567f extends View.BaseSavedState {
        public static final Parcelable.Creator<C3567f> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f14041a;

        /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3567f createFromParcel(Parcel parcel) {
                return new C3567f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3567f[] newArray(int i10) {
                return new C3567f[i10];
            }
        }

        C3567f(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f14041a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f14041a);
        }

        C3567f(Parcel parcel) {
            super(parcel);
            this.f14041a = parcel.readInt();
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX INFO: renamed from: B */
    private View m14648B(boolean z10, int i10, int i11) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z12 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom());
                    if (z11) {
                        if (z12 && z13) {
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else if (z13) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: E */
    private float m14649E(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f14020a * 0.015f));
        float f10 = f14007K;
        return (float) (((double) (this.f14020a * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    /* JADX INFO: renamed from: G */
    private boolean m14650G(int i10, int i11) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i11 >= childAt.getTop() - scrollY && i11 < childAt.getBottom() - scrollY && i10 >= childAt.getLeft() && i10 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    private void m14651H() {
        VelocityTracker velocityTracker = this.f14032s;
        if (velocityTracker == null) {
            this.f14032s = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: I */
    private void m14652I() {
        this.f14023d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f14035v = viewConfiguration.getScaledTouchSlop();
        this.f14036w = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f14037x = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: J */
    private void m14653J() {
        if (this.f14032s == null) {
            this.f14032s = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: K */
    private void m14654K(int i10, int i11) {
        this.f14027n = i10;
        this.f14038y = i11;
        m14688f0(2, 0);
    }

    /* JADX INFO: renamed from: L */
    private boolean m14655L(View view) {
        return !m14657N(view, 0, getHeight());
    }

    /* JADX INFO: renamed from: M */
    private static boolean m14656M(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m14656M((View) parent, view2);
    }

    /* JADX INFO: renamed from: N */
    private boolean m14657N(View view, int i10, int i11) {
        view.getDrawingRect(this.f14022c);
        offsetDescendantRectToMyCoords(view, this.f14022c);
        return this.f14022c.bottom + i10 >= getScrollY() && this.f14022c.top - i10 <= getScrollY() + i11;
    }

    /* JADX INFO: renamed from: O */
    private void m14658O(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f14015F.m5972e(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    /* JADX INFO: renamed from: P */
    private void m14659P(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f14038y) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f14027n = (int) motionEvent.getY(i10);
            this.f14038y = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f14032s;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private void m14660S() {
        VelocityTracker velocityTracker = this.f14032s;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f14032s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX INFO: renamed from: T */
    private int m14661T(int i10, float f10) {
        float fM14753d;
        int iRound;
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        float f11 = 0.0f;
        if (AbstractC3571d.m14751b(this.f14024e) == 0.0f) {
            if (AbstractC3571d.m14751b(this.f14025f) != 0.0f) {
                fM14753d = AbstractC3571d.m14753d(this.f14025f, height, 1.0f - width);
                if (AbstractC3571d.m14751b(this.f14025f) == 0.0f) {
                    this.f14025f.onRelease();
                }
            }
            iRound = Math.round(f11 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fM14753d = -AbstractC3571d.m14753d(this.f14024e, -height, width);
        if (AbstractC3571d.m14751b(this.f14024e) == 0.0f) {
            this.f14024e.onRelease();
        }
        f11 = fM14753d;
        iRound = Math.round(f11 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    /* JADX INFO: renamed from: U */
    private void m14662U(boolean z10) {
        if (z10) {
            m14688f0(2, 1);
        } else {
            m14689h0(1);
        }
        this.f14012C = getScrollY();
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: V */
    private boolean m14663V(int i10, int i11, int i12) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z10 = false;
        boolean z11 = i10 == 33;
        View viewM14648B = m14648B(z11, i11, i12);
        if (viewM14648B == null) {
            viewM14648B = this;
        }
        if (i11 < scrollY || i12 > i13) {
            m14664W(z11 ? i11 - scrollY : i12 - i13, 0, 1, true);
            z10 = true;
        }
        if (viewM14648B != findFocus()) {
            viewM14648B.requestFocus(i10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: W */
    private int m14664W(int i10, int i11, int i12, boolean z10) {
        return m14684X(i10, -1, null, i11, i12, z10);
    }

    /* JADX INFO: renamed from: Y */
    private void m14665Y(View view) {
        view.getDrawingRect(this.f14022c);
        offsetDescendantRectToMyCoords(view, this.f14022c);
        int iM14691t = m14691t(this.f14022c);
        if (iM14691t != 0) {
            scrollBy(0, iM14691t);
        }
    }

    /* JADX INFO: renamed from: Z */
    private boolean m14666Z(Rect rect, boolean z10) {
        int iM14691t = m14691t(rect);
        boolean z11 = iM14691t != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iM14691t);
                return z11;
            }
            m14685b0(0, iM14691t);
        }
        return z11;
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m14667a0(EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        return m14649E(-i10) < AbstractC3571d.m14751b(edgeEffect) * ((float) getHeight());
    }

    /* JADX INFO: renamed from: c0 */
    private void m14668c0(int i10, int i11, int i12, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f14021b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f14023d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, i12);
            m14662U(z10);
        } else {
            if (!this.f14023d.isFinished()) {
                m14670h();
            }
            scrollBy(i10, i11);
        }
        this.f14021b = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m14669g0(MotionEvent motionEvent) {
        boolean z10;
        if (AbstractC3571d.m14751b(this.f14024e) != 0.0f) {
            AbstractC3571d.m14753d(this.f14024e, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        if (AbstractC3571d.m14751b(this.f14025f) == 0.0f) {
            return z10;
        }
        AbstractC3571d.m14753d(this.f14025f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private C1601J getScrollFeedbackProvider() {
        if (this.f14026i == null) {
            this.f14026i = C1601J.m6005a(this);
        }
        return this.f14026i;
    }

    /* JADX INFO: renamed from: h */
    private void m14670h() {
        this.f14023d.abortAnimation();
        m14689h0(1);
    }

    /* JADX INFO: renamed from: q */
    private boolean m14672q() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    /* JADX INFO: renamed from: r */
    private boolean m14673r() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    private static int m14674s(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    /* JADX INFO: renamed from: x */
    private void m14675x(int i10) {
        if (i10 != 0) {
            if (this.f14034u) {
                m14685b0(0, i10);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m14676y(int i10) {
        if (AbstractC3571d.m14751b(this.f14024e) != 0.0f) {
            if (m14667a0(this.f14024e, i10)) {
                this.f14024e.onAbsorb(i10);
                return true;
            }
            mo14679C(-i10);
            return true;
        }
        if (AbstractC3571d.m14751b(this.f14025f) == 0.0f) {
            return false;
        }
        int i11 = -i10;
        if (m14667a0(this.f14025f, i11)) {
            this.f14025f.onAbsorb(i11);
            return true;
        }
        mo14679C(i11);
        return true;
    }

    /* JADX INFO: renamed from: z */
    private void m14677z() {
        this.f14038y = -1;
        this.f14031r = false;
        m14660S();
        m14689h0(0);
        this.f14024e.onRelease();
        this.f14025f.onRelease();
    }

    /* JADX INFO: renamed from: A */
    public boolean mo14678A(KeyEvent keyEvent) {
        this.f14022c.setEmpty();
        if (!m14673r()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? m14680D(33) : m14690p(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? m14680D(130) : m14690p(130);
            }
            if (keyCode == 62) {
                m14683R(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return m14680D(33);
            }
            if (keyCode == 93) {
                return m14680D(130);
            }
            if (keyCode == 122) {
                m14683R(33);
                return false;
            }
            if (keyCode == 123) {
                m14683R(130);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public void mo14679C(int i10) {
        if (getChildCount() > 0) {
            this.f14023d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, 0);
            m14662U(true);
            if (Build.VERSION.SDK_INT >= 35) {
                C3564c.m14696a(this, Math.abs(this.f14023d.getCurrVelocity()));
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean m14680D(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f14022c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f14022c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f14022c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f14022c;
        return m14663V(i10, rect3.top, rect3.bottom);
    }

    /* JADX INFO: renamed from: F */
    public boolean m14681F(int i10) {
        return this.f14015F.m5975k(i10);
    }

    /* JADX INFO: renamed from: Q */
    boolean m14682Q(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        boolean z11;
        boolean z12;
        int i18;
        int overScrollMode = getOverScrollMode();
        boolean z13 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z14 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        int i19 = i12 + i10;
        int i20 = !z15 ? 0 : i16;
        int i21 = i13 + i11;
        int i22 = !z16 ? 0 : i17;
        int i23 = -i20;
        int i24 = i20 + i14;
        int i25 = -i22;
        int i26 = i22 + i15;
        if (i19 > i24) {
            i19 = i24;
            z11 = true;
        } else if (i19 < i23) {
            z11 = true;
            i19 = i23;
        } else {
            z11 = false;
        }
        if (i21 > i26) {
            i21 = i26;
            z12 = true;
        } else if (i21 < i25) {
            z12 = true;
            i21 = i25;
        } else {
            z12 = false;
        }
        if (!z12 || m14681F(1)) {
            i18 = i19;
        } else {
            int i27 = i19;
            this.f14023d.springBack(i27, i21, 0, 0, 0, getScrollRange());
            i18 = i27;
        }
        onOverScrolled(i18, i21, z11, z12);
        return z11 || z12;
    }

    /* JADX INFO: renamed from: R */
    public boolean m14683R(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        if (z10) {
            this.f14022c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f14022c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f14022c.top = getScrollY() - height;
            Rect rect2 = this.f14022c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f14022c;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return m14663V(i10, i11, i12);
    }

    /* JADX INFO: renamed from: X */
    int m14684X(int i10, int i11, MotionEvent motionEvent, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        VelocityTracker velocityTracker;
        if (i13 == 1) {
            m14688f0(2, i13);
        }
        boolean z11 = false;
        if (m14693v(0, i10, this.f14010A, this.f14039z, i13)) {
            int i16 = i10 - this.f14010A[1];
            i15 = this.f14039z[1];
            i14 = i16;
        } else {
            i14 = i10;
            i15 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z12 = m14672q() && !z10;
        int i17 = i14;
        boolean z13 = m14682Q(0, i14, 0, scrollY, 0, scrollRange, 0, 0, true) && !m14681F(i13);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().m6007c(motionEvent.getDeviceId(), motionEvent.getSource(), i11, scrollY2);
        }
        int[] iArr = this.f14010A;
        iArr[1] = 0;
        m14694w(0, scrollY2, 0, i17 - scrollY2, this.f14039z, i13, iArr);
        int i18 = i15 + this.f14039z[1];
        int i19 = i17 - this.f14010A[1];
        int i20 = scrollY + i19;
        if (i20 < 0) {
            if (z12) {
                AbstractC3571d.m14753d(this.f14024e, (-i19) / getHeight(), i12 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().m6006b(motionEvent.getDeviceId(), motionEvent.getSource(), i11, true);
                }
                if (!this.f14025f.isFinished()) {
                    this.f14025f.onRelease();
                }
            }
        } else if (i20 > scrollRange && z12) {
            AbstractC3571d.m14753d(this.f14025f, i19 / getHeight(), 1.0f - (i12 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().m6006b(motionEvent.getDeviceId(), motionEvent.getSource(), i11, false);
            }
            if (!this.f14024e.isFinished()) {
                this.f14024e.onRelease();
            }
        }
        if (this.f14024e.isFinished() && this.f14025f.isFinished()) {
            z11 = z13;
        } else {
            postInvalidateOnAnimation();
        }
        if (z11 && i13 == 0 && (velocityTracker = this.f14032s) != null) {
            velocityTracker.clear();
        }
        if (i13 == 1) {
            m14689h0(i13);
            this.f14024e.onRelease();
            this.f14025f.onRelease();
        }
        return i18;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m14685b0(int i10, int i11) {
        m14668c0(i10, i11, 250, false);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f14023d.isFinished()) {
            return;
        }
        this.f14023d.computeScrollOffset();
        int currY = this.f14023d.getCurrY();
        int iM14692u = m14692u(currY - this.f14012C);
        this.f14012C = currY;
        int[] iArr = this.f14010A;
        iArr[1] = 0;
        m14693v(0, iM14692u, iArr, null, 1);
        int i10 = iM14692u - this.f14010A[1];
        int scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            C3564c.m14696a(this, Math.abs(this.f14023d.getCurrVelocity()));
        }
        if (i10 != 0) {
            int scrollY = getScrollY();
            m14682Q(0, i10, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i11 = i10 - scrollY2;
            int[] iArr2 = this.f14010A;
            iArr2[1] = 0;
            m14694w(0, scrollY2, 0, i11, this.f14039z, 1, iArr2);
            i10 = i11 - this.f14010A[1];
        }
        if (i10 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i10 < 0) {
                    if (this.f14024e.isFinished()) {
                        this.f14024e.onAbsorb((int) this.f14023d.getCurrVelocity());
                    }
                } else if (this.f14025f.isFinished()) {
                    this.f14025f.onAbsorb((int) this.f14023d.getCurrVelocity());
                }
            }
            m14670h();
        }
        if (this.f14023d.isFinished()) {
            m14689h0(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    /* JADX INFO: renamed from: d0 */
    void m14686d0(int i10, int i11, int i12, boolean z10) {
        m14668c0(i10 - getScrollX(), i11 - getScrollY(), i12, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || mo14678A(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f14015F.m5968a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f14015F.m5969b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return m14693v(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f14015F.m5973f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f14024e.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (C3563b.m14695a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (C3563b.m14695a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f14024e.setSize(width, height);
            if (this.f14024e.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f14025f.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (C3563b.m14695a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (C3563b.m14695a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f14025f.setSize(width2, height2);
        if (this.f14025f.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX INFO: renamed from: e0 */
    void m14687e0(int i10, int i11, boolean z10) {
        m14686d0(i10, i11, 250, z10);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m14688f0(int i10, int i11) {
        return this.f14015F.m5979p(i10, i11);
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f14014E.m5991a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    float getVerticalScrollFactorCompat() {
        if (this.f14016G == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f14016G = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f14016G;
    }

    /* JADX INFO: renamed from: h0 */
    public void m14689h0(int i10) {
        this.f14015F.m5981r(i10);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m14681F(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f14015F.m5976l();
    }

    @Override // p156N.InterfaceC1589D
    /* JADX INFO: renamed from: j */
    public void mo5989j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        m14658O(i13, i14, iArr);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: k */
    public void mo5983k(View view, int i10, int i11, int i12, int i13, int i14) {
        m14658O(i13, i14, null);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: l */
    public boolean mo5984l(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: m */
    public void mo5985m(View view, View view2, int i10, int i11) {
        this.f14014E.m5993c(view, view2, i10, i11);
        m14688f0(2, i11);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: n */
    public void mo5986n(View view, int i10) {
        this.f14014E.m5995e(view, i10);
        m14689h0(i10);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: o */
    public void mo5987o(View view, int i10, int i11, int[] iArr, int i12) {
        m14693v(i10, i11, iArr, null, i12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14029p = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i10;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f14031r) {
            if (AbstractC1583A.m5962a(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i10 = 9;
                width = (int) motionEvent.getX();
            } else if (AbstractC1583A.m5962a(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i10 = 26;
                axisValue = axisValue2;
            } else {
                i10 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                m14684X(-((int) (axisValue * getVerticalScrollFactorCompat())), i10, motionEvent, width, 1, AbstractC1583A.m5962a(motionEvent, 8194));
                if (i10 == 0) {
                    return true;
                }
                this.f14019J.m6353g(motionEvent, i10);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f14031r) {
            return true;
        }
        int i10 = action & JfifUtil.MARKER_FIRST_BYTE;
        if (i10 == 0) {
            int y10 = (int) motionEvent.getY();
            if (m14650G((int) motionEvent.getX(), y10)) {
                this.f14027n = y10;
                this.f14038y = motionEvent.getPointerId(0);
                m14651H();
                this.f14032s.addMovement(motionEvent);
                this.f14023d.computeScrollOffset();
                if (!m14669g0(motionEvent) && this.f14023d.isFinished()) {
                    z10 = false;
                }
                this.f14031r = z10;
                m14688f0(2, 0);
            } else {
                if (!m14669g0(motionEvent) && this.f14023d.isFinished()) {
                    z10 = false;
                }
                this.f14031r = z10;
                m14660S();
            }
        } else if (i10 == 1) {
            this.f14031r = false;
            this.f14038y = -1;
            m14660S();
            if (this.f14023d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m14689h0(0);
        } else if (i10 == 2) {
            int i11 = this.f14038y;
            if (i11 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i11);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                } else {
                    int y11 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y11 - this.f14027n) > this.f14035v && (2 & getNestedScrollAxes()) == 0) {
                        this.f14031r = true;
                        this.f14027n = y11;
                        m14653J();
                        this.f14032s.addMovement(motionEvent);
                        this.f14011B = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i10 == 3) {
            this.f14031r = false;
            this.f14038y = -1;
            m14660S();
            if (this.f14023d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m14689h0(0);
        } else if (i10 == 6) {
            m14659P(motionEvent);
        }
        return this.f14031r;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int measuredHeight = 0;
        this.f14028o = false;
        View view = this.f14030q;
        if (view != null && m14656M(view, this)) {
            m14665Y(this.f14030q);
        }
        this.f14030q = null;
        if (!this.f14029p) {
            if (this.f14013D != null) {
                scrollTo(getScrollX(), this.f14013D.f14041a);
                this.f14013D = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM14674s = m14674s(scrollY, paddingTop, measuredHeight);
            if (iM14674s != scrollY) {
                scrollTo(getScrollX(), iM14674s);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f14029p = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f14033t && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        mo14679C((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        mo5987o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        m14658O(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        mo5985m(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i10) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus == null || m14655L(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3567f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3567f c3567f = (C3567f) parcelable;
        super.onRestoreInstanceState(c3567f.getSuperState());
        this.f14013D = c3567f;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C3567f c3567f = new C3567f(super.onSaveInstanceState());
        c3567f.f14041a = getScrollY();
        return c3567f;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        InterfaceC3566e interfaceC3566e = this.f14017H;
        if (interfaceC3566e != null) {
            interfaceC3566e.m14697a(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m14657N(viewFindFocus, 0, i13)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f14022c);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f14022c);
        m14675x(m14691t(this.f14022c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return mo5984l(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo5986n(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        m14653J();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14011B = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f14011B);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (nestedScrollView.getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.f14031r && (parent = nestedScrollView.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.f14023d.isFinished()) {
                nestedScrollView.m14670h();
            }
            nestedScrollView.m14654K((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f14038y);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f14038y + " in onTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i10 = this.f14027n - y10;
                    int iM14661T = i10 - m14661T(i10, motionEvent.getX(iFindPointerIndex));
                    if (!this.f14031r && Math.abs(iM14661T) > this.f14035v) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f14031r = true;
                        iM14661T = iM14661T > 0 ? iM14661T - this.f14035v : iM14661T + this.f14035v;
                    }
                    int i11 = iM14661T;
                    if (this.f14031r) {
                        nestedScrollView = this;
                        int iM14684X = nestedScrollView.m14684X(i11, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        nestedScrollView.f14027n = y10 - iM14684X;
                        nestedScrollView.f14011B += iM14684X;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f14031r && getChildCount() > 0 && this.f14023d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m14677z();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f14027n = (int) motionEvent.getY(actionIndex);
                this.f14038y = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m14659P(motionEvent);
                this.f14027n = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f14038y));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.f14032s;
            velocityTracker.computeCurrentVelocity(1000, nestedScrollView.f14037x);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.f14038y);
            if (Math.abs(yVelocity) >= nestedScrollView.f14036w) {
                if (!nestedScrollView.m14676y(yVelocity)) {
                    int i12 = -yVelocity;
                    float f10 = i12;
                    if (!nestedScrollView.dispatchNestedPreFling(0.0f, f10)) {
                        nestedScrollView.dispatchNestedFling(0.0f, f10, true);
                        nestedScrollView.mo14679C(i12);
                    }
                }
            } else if (nestedScrollView.f14023d.springBack(nestedScrollView.getScrollX(), nestedScrollView.getScrollY(), 0, 0, 0, nestedScrollView.getScrollRange())) {
                nestedScrollView.postInvalidateOnAnimation();
            }
            nestedScrollView.m14677z();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.f14032s;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public boolean m14690p(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m14657N(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m14664W(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f14022c);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f14022c);
            m14664W(m14691t(this.f14022c), 0, 1, true);
            viewFindNextFocus.requestFocus(i10);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && m14655L(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f14028o) {
            this.f14030q = view2;
        } else {
            m14665Y(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m14666Z(rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            m14660S();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f14028o = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM14674s = m14674s(i10, width, width2);
            int iM14674s2 = m14674s(i11, height, height2);
            if (iM14674s == getScrollX() && iM14674s2 == getScrollY()) {
                return;
            }
            super.scrollTo(iM14674s, iM14674s2);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f14033t) {
            this.f14033t = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f14015F.m5977m(z10);
    }

    public void setOnScrollChangeListener(InterfaceC3566e interfaceC3566e) {
        this.f14017H = interfaceC3566e;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f14034u = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return m14688f0(i10, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        m14689h0(0);
    }

    /* JADX INFO: renamed from: t */
    protected int m14691t(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i11, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX INFO: renamed from: u */
    int m14692u(int i10) {
        int height = getHeight();
        if (i10 > 0 && AbstractC3571d.m14751b(this.f14024e) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * AbstractC3571d.m14753d(this.f14024e, ((-i10) * 4.0f) / height, 0.5f));
            if (iRound != i10) {
                this.f14024e.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || AbstractC3571d.m14751b(this.f14025f) == 0.0f) {
            return i10;
        }
        float f10 = height;
        int iRound2 = Math.round((f10 / 4.0f) * AbstractC3571d.m14753d(this.f14025f, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            this.f14025f.finish();
        }
        return i10 - iRound2;
    }

    /* JADX INFO: renamed from: v */
    public boolean m14693v(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return this.f14015F.m5971d(i10, i11, iArr, iArr2, i12);
    }

    /* JADX INFO: renamed from: w */
    public void m14694w(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        this.f14015F.m5972e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC9373a.f35099c);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14022c = new Rect();
        this.f14028o = true;
        this.f14029p = false;
        this.f14030q = null;
        this.f14031r = false;
        this.f14034u = true;
        this.f14038y = -1;
        this.f14039z = new int[2];
        this.f14010A = new int[2];
        C3565d c3565d = new C3565d();
        this.f14018I = c3565d;
        this.f14019J = new C1650o(getContext(), c3565d);
        this.f14024e = AbstractC3571d.m14750a(context, attributeSet);
        this.f14025f = AbstractC3571d.m14750a(context, attributeSet);
        this.f14020a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        m14652I();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f14009M, i10, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f14014E = new C1591E(this);
        this.f14015F = new C1585B(this);
        setNestedScrollingEnabled(true);
        AbstractC1618W.m6104i0(this, f14008L);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
