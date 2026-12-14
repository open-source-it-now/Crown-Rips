package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.common.api.Api;

/* JADX INFO: renamed from: com.google.android.material.appbar.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5140a extends AbstractC5142c {

    /* JADX INFO: renamed from: d */
    private Runnable f20369d;

    /* JADX INFO: renamed from: e */
    OverScroller f20370e;

    /* JADX INFO: renamed from: f */
    private boolean f20371f;

    /* JADX INFO: renamed from: g */
    private int f20372g;

    /* JADX INFO: renamed from: h */
    private int f20373h;

    /* JADX INFO: renamed from: i */
    private int f20374i;

    /* JADX INFO: renamed from: j */
    private VelocityTracker f20375j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final CoordinatorLayout f20376a;

        /* JADX INFO: renamed from: b */
        private final View f20377b;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f20376a = coordinatorLayout;
            this.f20377b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f20377b == null || (overScroller = AbstractC5140a.this.f20370e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC5140a.this.mo22370M(this.f20376a, this.f20377b);
                return;
            }
            AbstractC5140a abstractC5140a = AbstractC5140a.this;
            abstractC5140a.m22406O(this.f20376a, this.f20377b, abstractC5140a.f20370e.getCurrY());
            this.f20377b.postOnAnimation(this);
        }
    }

    public AbstractC5140a() {
        this.f20372g = -1;
        this.f20374i = -1;
    }

    /* JADX INFO: renamed from: H */
    private void m22403H() {
        if (this.f20375j == null) {
            this.f20375j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: D */
    public boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f20375j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f20375j.computeCurrentVelocity(1000);
                m22404I(coordinatorLayout, view, -mo22368K(view), 0, this.f20375j.getYVelocity(this.f20372g));
                z10 = true;
            }
            this.f20371f = false;
            this.f20372g = -1;
            velocityTracker = this.f20375j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f20375j = null;
            }
            velocityTracker2 = this.f20375j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f20371f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f20372g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f20373h - y10;
            this.f20373h = y10;
            m22405N(coordinatorLayout, view, i10, mo22367J(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f20372g = motionEvent.getPointerId(i11);
                this.f20373h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f20375j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f20371f || z10;
        z10 = false;
        this.f20371f = false;
        this.f20372g = -1;
        velocityTracker = this.f20375j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f20375j = null;
        }
        velocityTracker2 = this.f20375j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f20371f) {
        }
    }

    /* JADX INFO: renamed from: G */
    abstract boolean mo22366G(View view);

    /* JADX INFO: renamed from: I */
    final boolean m22404I(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, float f10) {
        Runnable runnable = this.f20369d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f20369d = null;
        }
        if (this.f20370e == null) {
            this.f20370e = new OverScroller(view.getContext());
        }
        this.f20370e.fling(0, mo22390E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f20370e.computeScrollOffset()) {
            mo22370M(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f20369d = aVar;
        view.postOnAnimation(aVar);
        return true;
    }

    /* JADX INFO: renamed from: J */
    abstract int mo22367J(View view);

    /* JADX INFO: renamed from: K */
    abstract int mo22368K(View view);

    /* JADX INFO: renamed from: L */
    abstract int mo22369L();

    /* JADX INFO: renamed from: M */
    abstract void mo22370M(CoordinatorLayout coordinatorLayout, View view);

    /* JADX INFO: renamed from: N */
    final int m22405N(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        return mo22371P(coordinatorLayout, view, mo22369L() - i10, i11, i12);
    }

    /* JADX INFO: renamed from: O */
    int m22406O(CoordinatorLayout coordinatorLayout, View view, int i10) {
        return mo22371P(coordinatorLayout, view, i10, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: P */
    abstract int mo22371P(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: k */
    public boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f20374i < 0) {
            this.f20374i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f20371f) {
            int i10 = this.f20372g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f20373h) > this.f20374i) {
                this.f20373h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f20372g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = mo22366G(view) && coordinatorLayout.m14370z(view, x10, y11);
            this.f20371f = z10;
            if (z10) {
                this.f20373h = y11;
                this.f20372g = motionEvent.getPointerId(0);
                m22403H();
                OverScroller overScroller = this.f20370e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f20370e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f20375j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public AbstractC5140a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20372g = -1;
        this.f20374i = -1;
    }
}
