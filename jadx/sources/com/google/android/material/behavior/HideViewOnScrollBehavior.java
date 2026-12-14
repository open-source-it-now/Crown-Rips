package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p173O4.AbstractC1785a;
import p185P4.AbstractC1910a;
import p332b5.AbstractC3992d;
import p627z.AbstractC9471b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: o */
    private static final int f20410o = AbstractC1785a.f5928t;

    /* JADX INFO: renamed from: p */
    private static final int f20411p = AbstractC1785a.f5930v;

    /* JADX INFO: renamed from: q */
    private static final int f20412q = AbstractC1785a.f5897A;

    /* JADX INFO: renamed from: a */
    private AbstractC5154d f20413a;

    /* JADX INFO: renamed from: b */
    private AccessibilityManager f20414b;

    /* JADX INFO: renamed from: c */
    private AccessibilityManager.TouchExplorationStateChangeListener f20415c;

    /* JADX INFO: renamed from: d */
    private boolean f20416d;

    /* JADX INFO: renamed from: e */
    private final LinkedHashSet f20417e;

    /* JADX INFO: renamed from: f */
    private int f20418f;

    /* JADX INFO: renamed from: g */
    private int f20419g;

    /* JADX INFO: renamed from: h */
    private TimeInterpolator f20420h;

    /* JADX INFO: renamed from: i */
    private TimeInterpolator f20421i;

    /* JADX INFO: renamed from: j */
    private int f20422j;

    /* JADX INFO: renamed from: k */
    private int f20423k;

    /* JADX INFO: renamed from: l */
    private int f20424l;

    /* JADX INFO: renamed from: m */
    private ViewPropertyAnimator f20425m;

    /* JADX INFO: renamed from: n */
    private boolean f20426n;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5147b extends AnimatorListenerAdapter {
        C5147b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.f20425m = null;
        }
    }

    public HideViewOnScrollBehavior() {
        this.f20416d = true;
        this.f20417e = new LinkedHashSet();
        this.f20422j = 0;
        this.f20423k = 2;
        this.f20424l = 0;
        this.f20426n = false;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m22432E(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z10) {
        if (hideViewOnScrollBehavior.f20416d && z10 && hideViewOnScrollBehavior.m22445O()) {
            hideViewOnScrollBehavior.m22446R(view);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m22437J(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f20425m = this.f20413a.mo22464d(view, i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new C5147b());
    }

    /* JADX INFO: renamed from: K */
    private void m22438K(final View view) {
        if (this.f20414b == null) {
            this.f20414b = (AccessibilityManager) AbstractC9471b.m40262k(view.getContext(), AccessibilityManager.class);
        }
        if (this.f20414b == null || this.f20415c != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: Q4.b
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                HideViewOnScrollBehavior.m22432E(this.f7129a, view, z10);
            }
        };
        this.f20415c = touchExplorationStateChangeListener;
        this.f20414b.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5146a());
    }

    /* JADX INFO: renamed from: L */
    private boolean m22439L(int i10) {
        return i10 == 80 || i10 == 81;
    }

    /* JADX INFO: renamed from: M */
    private boolean m22440M(int i10) {
        return i10 == 3 || i10 == 19;
    }

    /* JADX INFO: renamed from: P */
    private void m22441P(View view, int i10) {
        if (this.f20426n) {
            return;
        }
        int i11 = ((CoordinatorLayout.C3529e) view.getLayoutParams()).f13847c;
        if (m22439L(i11)) {
            m22442Q(1);
        } else {
            m22442Q(m22440M(Gravity.getAbsoluteGravity(i11, i10)) ? 2 : 0);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m22442Q(int i10) {
        AbstractC5154d abstractC5154d = this.f20413a;
        if (abstractC5154d == null || abstractC5154d.mo22463c() != i10) {
            if (i10 == 0) {
                this.f20413a = new C5153c();
                return;
            }
            if (i10 == 1) {
                this.f20413a = new C5151a();
                return;
            }
            if (i10 == 2) {
                this.f20413a = new C5152b();
                return;
            }
            throw new IllegalArgumentException("Invalid view edge position value: " + i10 + ". Must be 0, 1 or 2.");
        }
    }

    /* JADX INFO: renamed from: V */
    private void m22443V(View view, int i10) {
        this.f20423k = i10;
        Iterator it = this.f20417e.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: A */
    public boolean mo14371A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: N */
    public boolean m22444N() {
        return this.f20423k == 2;
    }

    /* JADX INFO: renamed from: O */
    public boolean m22445O() {
        return this.f20423k == 1;
    }

    /* JADX INFO: renamed from: R */
    public void m22446R(View view) {
        m22447S(view, true);
    }

    /* JADX INFO: renamed from: S */
    public void m22447S(View view, boolean z10) {
        if (m22444N()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f20425m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m22443V(view, 2);
        int iMo22462b = this.f20413a.mo22462b();
        if (z10) {
            m22437J(view, iMo22462b, this.f20418f, this.f20420h);
        } else {
            this.f20413a.mo22465e(view, iMo22462b);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m22448T(View view) {
        m22449U(view, true);
    }

    /* JADX INFO: renamed from: U */
    public void m22449U(View view, boolean z10) {
        AccessibilityManager accessibilityManager;
        if (m22445O()) {
            return;
        }
        if (this.f20416d && (accessibilityManager = this.f20414b) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f20425m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m22443V(view, 1);
        int i10 = this.f20422j + this.f20424l;
        if (z10) {
            m22437J(view, i10, this.f20419g, this.f20421i);
        } else {
            this.f20413a.mo22465e(view, i10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        m22438K(view);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        m22441P(view, i10);
        this.f20422j = this.f20413a.mo22461a(view, marginLayoutParams);
        this.f20418f = AbstractC3992d.m18204f(view.getContext(), f20410o, JfifUtil.MARKER_APP1);
        this.f20419g = AbstractC3992d.m18204f(view.getContext(), f20411p, 175);
        Context context = view.getContext();
        int i11 = f20412q;
        this.f20420h = AbstractC3992d.m18205g(context, i11, AbstractC1910a.f6820d);
        this.f20421i = AbstractC3992d.m18205g(view.getContext(), i11, AbstractC1910a.f6819c);
        return super.mo14386l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: t */
    public void mo14394t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            m22448T(view);
        } else if (i11 < 0) {
            m22446R(view);
        }
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20416d = true;
        this.f20417e = new LinkedHashSet();
        this.f20422j = 0;
        this.f20423k = 2;
        this.f20424l = 0;
        this.f20426n = false;
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnAttachStateChangeListenerC5146a implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC5146a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideViewOnScrollBehavior.this.f20415c == null || HideViewOnScrollBehavior.this.f20414b == null) {
                return;
            }
            HideViewOnScrollBehavior.this.f20414b.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.f20415c);
            HideViewOnScrollBehavior.this.f20415c = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
