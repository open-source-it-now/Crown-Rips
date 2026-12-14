package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3886c extends AbstractC3883E {

    /* JADX INFO: renamed from: androidx.transition.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AnimatorListenerAdapter implements AbstractC3894k.f {

        /* JADX INFO: renamed from: a */
        private final View f15794a;

        /* JADX INFO: renamed from: b */
        private boolean f15795b = false;

        a(View view) {
            this.f15794a = view;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
            this.f15794a.setTag(AbstractC3891h.f15818d, Float.valueOf(this.f15794a.getVisibility() == 0 ? AbstractC3908y.m17667b(this.f15794a) : 0.0f));
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
            this.f15794a.setTag(AbstractC3891h.f15818d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            AbstractC3908y.m17670e(this.f15794a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f15794a.hasOverlappingRendering() && this.f15794a.getLayerType() == 0) {
                this.f15795b = true;
                this.f15794a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f15795b) {
                this.f15794a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            AbstractC3908y.m17670e(this.f15794a, 1.0f);
            AbstractC3908y.m17666a(this.f15794a);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: f */
        public void mo17574f(AbstractC3894k abstractC3894k, boolean z10) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
        }
    }

    public C3886c(int i10) {
        m17547m0(i10);
    }

    /* JADX INFO: renamed from: n0 */
    private Animator m17572n0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        AbstractC3908y.m17670e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) AbstractC3908y.f15896b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        m17635y().mo17613a(aVar);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: o0 */
    private static float m17573o0(C3905v c3905v, float f10) {
        Float f11;
        return (c3905v == null || (f11 = (Float) c3905v.f15888a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.AbstractC3883E
    /* JADX INFO: renamed from: i0 */
    public Animator mo17542i0(ViewGroup viewGroup, View view, C3905v c3905v, C3905v c3905v2) {
        AbstractC3908y.m17668c(view);
        return m17572n0(view, m17573o0(c3905v, 0.0f), 1.0f);
    }

    @Override // androidx.transition.AbstractC3883E, androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: k */
    public void mo17544k(C3905v c3905v) {
        super.mo17544k(c3905v);
        Float fValueOf = (Float) c3905v.f15889b.getTag(AbstractC3891h.f15818d);
        if (fValueOf == null) {
            fValueOf = c3905v.f15889b.getVisibility() == 0 ? Float.valueOf(AbstractC3908y.m17667b(c3905v.f15889b)) : Float.valueOf(0.0f);
        }
        c3905v.f15888a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.AbstractC3883E
    /* JADX INFO: renamed from: k0 */
    public Animator mo17545k0(ViewGroup viewGroup, View view, C3905v c3905v, C3905v c3905v2) {
        AbstractC3908y.m17668c(view);
        Animator animatorM17572n0 = m17572n0(view, m17573o0(c3905v, 1.0f), 0.0f);
        if (animatorM17572n0 == null) {
            AbstractC3908y.m17670e(view, m17573o0(c3905v2, 1.0f));
        }
        return animatorM17572n0;
    }

    public C3886c() {
    }
}
