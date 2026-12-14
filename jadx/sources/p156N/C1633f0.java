package p156N;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: N.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1633f0 {

    /* JADX INFO: renamed from: a */
    private final WeakReference f5401a;

    /* JADX INFO: renamed from: N.f0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1635g0 f5402a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f5403b;

        a(InterfaceC1635g0 interfaceC1635g0, View view) {
            this.f5402a = interfaceC1635g0;
            this.f5403b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5402a.mo6292a(this.f5403b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5402a.mo6293b(this.f5403b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f5402a.mo6294c(this.f5403b);
        }
    }

    C1633f0(View view) {
        this.f5401a = new WeakReference(view);
    }

    /* JADX INFO: renamed from: h */
    private void m6280h(View view, InterfaceC1635g0 interfaceC1635g0) {
        if (interfaceC1635g0 != null) {
            view.animate().setListener(new a(interfaceC1635g0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public C1633f0 m6281b(float f10) {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m6282c() {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public long m6283d() {
        View view = (View) this.f5401a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public C1633f0 m6284e(long j10) {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C1633f0 m6285f(Interpolator interpolator) {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C1633f0 m6286g(InterfaceC1635g0 interfaceC1635g0) {
        View view = (View) this.f5401a.get();
        if (view != null) {
            m6280h(view, interfaceC1635g0);
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C1633f0 m6287i(long j10) {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C1633f0 m6288j(final InterfaceC1639i0 interfaceC1639i0) {
        final View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC1639i0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: N.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC1639i0.mo6297a(view);
                }
            } : null);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public void m6289k() {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* JADX INFO: renamed from: l */
    public C1633f0 m6290l(float f10) {
        View view = (View) this.f5401a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
