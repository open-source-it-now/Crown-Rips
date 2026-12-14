package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p173O4.AbstractC1785a;
import p185P4.AbstractC1910a;
import p332b5.AbstractC3992d;
import p627z.AbstractC9471b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: m */
    private static final int f20393m = AbstractC1785a.f5928t;

    /* JADX INFO: renamed from: n */
    private static final int f20394n = AbstractC1785a.f5930v;

    /* JADX INFO: renamed from: o */
    private static final int f20395o = AbstractC1785a.f5897A;

    /* JADX INFO: renamed from: a */
    private final LinkedHashSet f20396a;

    /* JADX INFO: renamed from: b */
    private int f20397b;

    /* JADX INFO: renamed from: c */
    private int f20398c;

    /* JADX INFO: renamed from: d */
    private TimeInterpolator f20399d;

    /* JADX INFO: renamed from: e */
    private TimeInterpolator f20400e;

    /* JADX INFO: renamed from: f */
    private int f20401f;

    /* JADX INFO: renamed from: g */
    private AccessibilityManager f20402g;

    /* JADX INFO: renamed from: h */
    private AccessibilityManager.TouchExplorationStateChangeListener f20403h;

    /* JADX INFO: renamed from: i */
    private boolean f20404i;

    /* JADX INFO: renamed from: j */
    private int f20405j;

    /* JADX INFO: renamed from: k */
    private int f20406k;

    /* JADX INFO: renamed from: l */
    private ViewPropertyAnimator f20407l;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5145b extends AnimatorListenerAdapter {
        C5145b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f20407l = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f20396a = new LinkedHashSet();
        this.f20401f = 0;
        this.f20404i = true;
        this.f20405j = 2;
        this.f20406k = 0;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m22418E(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z10) {
        if (!z10) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.m22426L()) {
            hideBottomViewOnScrollBehavior.m22430P(view);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m22423J(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f20407l = view.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new C5145b());
    }

    /* JADX INFO: renamed from: K */
    private void m22424K(final View view) {
        if (this.f20402g == null) {
            this.f20402g = (AccessibilityManager) AbstractC9471b.m40262k(view.getContext(), AccessibilityManager.class);
        }
        if (this.f20402g == null || this.f20403h != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: Q4.a
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                HideBottomViewOnScrollBehavior.m22418E(this.f7127a, view, z10);
            }
        };
        this.f20403h = touchExplorationStateChangeListener;
        this.f20402g.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5144a());
    }

    /* JADX INFO: renamed from: R */
    private void m22425R(View view, int i10) {
        this.f20405j = i10;
        Iterator it = this.f20396a.iterator();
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

    /* JADX INFO: renamed from: L */
    public boolean m22426L() {
        return this.f20405j == 1;
    }

    /* JADX INFO: renamed from: M */
    public boolean m22427M() {
        return this.f20405j == 2;
    }

    /* JADX INFO: renamed from: N */
    public void m22428N(View view) {
        m22429O(view, true);
    }

    /* JADX INFO: renamed from: O */
    public void m22429O(View view, boolean z10) {
        AccessibilityManager accessibilityManager;
        if (m22426L()) {
            return;
        }
        if (this.f20404i && (accessibilityManager = this.f20402g) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f20407l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m22425R(view, 1);
        int i10 = this.f20401f + this.f20406k;
        if (z10) {
            m22423J(view, i10, this.f20398c, this.f20400e);
        } else {
            view.setTranslationY(i10);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m22430P(View view) {
        m22431Q(view, true);
    }

    /* JADX INFO: renamed from: Q */
    public void m22431Q(View view, boolean z10) {
        if (m22427M()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f20407l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m22425R(view, 2);
        if (z10) {
            m22423J(view, 0, this.f20397b, this.f20399d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.f20401f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f20397b = AbstractC3992d.m18204f(view.getContext(), f20393m, JfifUtil.MARKER_APP1);
        this.f20398c = AbstractC3992d.m18204f(view.getContext(), f20394n, 175);
        Context context = view.getContext();
        int i11 = f20395o;
        this.f20399d = AbstractC3992d.m18205g(context, i11, AbstractC1910a.f6820d);
        this.f20400e = AbstractC3992d.m18205g(view.getContext(), i11, AbstractC1910a.f6819c);
        m22424K(view);
        return super.mo14386l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: t */
    public void mo14394t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            m22428N(view);
        } else if (i11 < 0) {
            m22430P(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20396a = new LinkedHashSet();
        this.f20401f = 0;
        this.f20404i = true;
        this.f20405j = 2;
        this.f20406k = 0;
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnAttachStateChangeListenerC5144a implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC5144a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideBottomViewOnScrollBehavior.this.f20403h == null || HideBottomViewOnScrollBehavior.this.f20402g == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.f20402g.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.f20403h);
            HideBottomViewOnScrollBehavior.this.f20403h = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
