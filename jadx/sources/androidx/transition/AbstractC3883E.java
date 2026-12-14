package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3883E extends AbstractC3894k {

    /* JADX INFO: renamed from: T */
    private static final String[] f15742T = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: S */
    private int f15743S = 3;

    /* JADX INFO: renamed from: androidx.transition.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AnimatorListenerAdapter implements AbstractC3894k.f {

        /* JADX INFO: renamed from: a */
        private final View f15744a;

        /* JADX INFO: renamed from: b */
        private final int f15745b;

        /* JADX INFO: renamed from: c */
        private final ViewGroup f15746c;

        /* JADX INFO: renamed from: d */
        private final boolean f15747d;

        /* JADX INFO: renamed from: e */
        private boolean f15748e;

        /* JADX INFO: renamed from: f */
        boolean f15749f = false;

        a(View view, int i10, boolean z10) {
            this.f15744a = view;
            this.f15745b = i10;
            this.f15746c = (ViewGroup) view.getParent();
            this.f15747d = z10;
            m17550i(true);
        }

        /* JADX INFO: renamed from: h */
        private void m17549h() {
            if (!this.f15749f) {
                AbstractC3908y.m17671f(this.f15744a, this.f15745b);
                ViewGroup viewGroup = this.f15746c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m17550i(false);
        }

        /* JADX INFO: renamed from: i */
        private void m17550i(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f15747d || this.f15748e == z10 || (viewGroup = this.f15746c) == null) {
                return;
            }
            this.f15748e = z10;
            AbstractC3907x.m17663a(viewGroup, z10);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
            m17550i(false);
            if (this.f15749f) {
                return;
            }
            AbstractC3908y.m17671f(this.f15744a, this.f15745b);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            abstractC3894k.mo17607T(this);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
            m17550i(true);
            if (this.f15749f) {
                return;
            }
            AbstractC3908y.m17671f(this.f15744a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15749f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m17549h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m17549h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                AbstractC3908y.m17671f(this.f15744a, 0);
                ViewGroup viewGroup = this.f15746c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.E$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b extends AnimatorListenerAdapter implements AbstractC3894k.f {

        /* JADX INFO: renamed from: a */
        private final ViewGroup f15750a;

        /* JADX INFO: renamed from: b */
        private final View f15751b;

        /* JADX INFO: renamed from: c */
        private final View f15752c;

        /* JADX INFO: renamed from: d */
        private boolean f15753d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f15750a = viewGroup;
            this.f15751b = view;
            this.f15752c = view2;
        }

        /* JADX INFO: renamed from: h */
        private void m17556h() {
            this.f15752c.setTag(AbstractC3891h.f15815a, null);
            this.f15750a.getOverlay().remove(this.f15751b);
            this.f15753d = false;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            abstractC3894k.mo17607T(this);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
            if (this.f15753d) {
                m17556h();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m17556h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f15750a.getOverlay().remove(this.f15751b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f15751b.getParent() == null) {
                this.f15750a.getOverlay().add(this.f15751b);
            } else {
                AbstractC3883E.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f15752c.setTag(AbstractC3891h.f15815a, this.f15751b);
                this.f15750a.getOverlay().add(this.f15751b);
                this.f15753d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m17556h();
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.E$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {

        /* JADX INFO: renamed from: a */
        boolean f15755a;

        /* JADX INFO: renamed from: b */
        boolean f15756b;

        /* JADX INFO: renamed from: c */
        int f15757c;

        /* JADX INFO: renamed from: d */
        int f15758d;

        /* JADX INFO: renamed from: e */
        ViewGroup f15759e;

        /* JADX INFO: renamed from: f */
        ViewGroup f15760f;

        c() {
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m17537g0(C3905v c3905v) {
        c3905v.f15888a.put("android:visibility:visibility", Integer.valueOf(c3905v.f15889b.getVisibility()));
        c3905v.f15888a.put("android:visibility:parent", c3905v.f15889b.getParent());
        int[] iArr = new int[2];
        c3905v.f15889b.getLocationOnScreen(iArr);
        c3905v.f15888a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: h0 */
    private c m17538h0(C3905v c3905v, C3905v c3905v2) {
        c cVar = new c();
        cVar.f15755a = false;
        cVar.f15756b = false;
        if (c3905v == null || !c3905v.f15888a.containsKey("android:visibility:visibility")) {
            cVar.f15757c = -1;
            cVar.f15759e = null;
        } else {
            cVar.f15757c = ((Integer) c3905v.f15888a.get("android:visibility:visibility")).intValue();
            cVar.f15759e = (ViewGroup) c3905v.f15888a.get("android:visibility:parent");
        }
        if (c3905v2 == null || !c3905v2.f15888a.containsKey("android:visibility:visibility")) {
            cVar.f15758d = -1;
            cVar.f15760f = null;
        } else {
            cVar.f15758d = ((Integer) c3905v2.f15888a.get("android:visibility:visibility")).intValue();
            cVar.f15760f = (ViewGroup) c3905v2.f15888a.get("android:visibility:parent");
        }
        if (c3905v != null && c3905v2 != null) {
            int i10 = cVar.f15757c;
            int i11 = cVar.f15758d;
            if (i10 != i11 || cVar.f15759e != cVar.f15760f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f15756b = false;
                        cVar.f15755a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f15756b = true;
                        cVar.f15755a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f15760f == null) {
                        cVar.f15756b = false;
                        cVar.f15755a = true;
                        return cVar;
                    }
                    if (cVar.f15759e == null) {
                        cVar.f15756b = true;
                        cVar.f15755a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (c3905v == null && cVar.f15758d == 0) {
                cVar.f15756b = true;
                cVar.f15755a = true;
                return cVar;
            }
            if (c3905v2 == null && cVar.f15757c == 0) {
                cVar.f15756b = false;
                cVar.f15755a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: F */
    public String[] mo17539F() {
        return f15742T;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: H */
    public boolean mo17540H(C3905v c3905v, C3905v c3905v2) {
        if (c3905v == null && c3905v2 == null) {
            return false;
        }
        if (c3905v != null && c3905v2 != null && c3905v2.f15888a.containsKey("android:visibility:visibility") != c3905v.f15888a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM17538h0 = m17538h0(c3905v, c3905v2);
        return cVarM17538h0.f15755a && (cVarM17538h0.f15757c == 0 || cVarM17538h0.f15758d == 0);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: f */
    public void mo17541f(C3905v c3905v) {
        m17537g0(c3905v);
    }

    /* JADX INFO: renamed from: i0 */
    public abstract Animator mo17542i0(ViewGroup viewGroup, View view, C3905v c3905v, C3905v c3905v2);

    /* JADX INFO: renamed from: j0 */
    public Animator m17543j0(ViewGroup viewGroup, C3905v c3905v, int i10, C3905v c3905v2, int i11) {
        if ((this.f15743S & 1) != 1 || c3905v2 == null) {
            return null;
        }
        if (c3905v == null) {
            View view = (View) c3905v2.f15889b.getParent();
            if (m17538h0(m17631u(view, false), m17602G(view, false)).f15755a) {
                return null;
            }
        }
        return mo17542i0(viewGroup, c3905v2.f15889b, c3905v, c3905v2);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: k */
    public void mo17544k(C3905v c3905v) {
        m17537g0(c3905v);
    }

    /* JADX INFO: renamed from: k0 */
    public abstract Animator mo17545k0(ViewGroup viewGroup, View view, C3905v c3905v, C3905v c3905v2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX INFO: renamed from: l0 */
    public Animator m17546l0(ViewGroup viewGroup, C3905v c3905v, int i10, C3905v c3905v2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.f15743S & 2) != 2 || c3905v == null) {
            return null;
        }
        View view3 = c3905v.f15889b;
        View viewM17659a = c3905v2 != null ? c3905v2.f15889b : null;
        View view4 = (View) view3.getTag(AbstractC3891h.f15815a);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewM17659a == null || viewM17659a.getParent() == null) {
                if (viewM17659a != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewM17659a = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewM17659a) {
                view = viewM17659a;
                z10 = false;
                viewM17659a = null;
            } else {
                viewM17659a = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m17538h0(m17602G(view5, true), m17631u(view5, true)).f15755a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f15826C) {
                            }
                        } else {
                            viewM17659a = AbstractC3904u.m17659a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewM17659a;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewM17659a;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            AbstractC3908y.m17671f(view2, 0);
            Animator animatorMo17545k0 = mo17545k0(viewGroup, view2, c3905v, c3905v2);
            if (animatorMo17545k0 == null) {
                AbstractC3908y.m17671f(view2, visibility);
                return animatorMo17545k0;
            }
            a aVar = new a(view2, i11, true);
            animatorMo17545k0.addListener(aVar);
            m17635y().mo17613a(aVar);
            return animatorMo17545k0;
        }
        if (!z11) {
            int[] iArr = (int[]) c3905v.f15888a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorMo17545k1 = mo17545k0(viewGroup, view4, c3905v, c3905v2);
        if (!z11) {
            if (animatorMo17545k1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorMo17545k1;
            }
            view3.setTag(AbstractC3891h.f15815a, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorMo17545k1.addListener(bVar);
            animatorMo17545k1.addPauseListener(bVar);
            m17635y().mo17613a(bVar);
        }
        return animatorMo17545k1;
    }

    /* JADX INFO: renamed from: m0 */
    public void m17547m0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f15743S = i10;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: o */
    public Animator mo17548o(ViewGroup viewGroup, C3905v c3905v, C3905v c3905v2) {
        c cVarM17538h0 = m17538h0(c3905v, c3905v2);
        if (!cVarM17538h0.f15755a) {
            return null;
        }
        if (cVarM17538h0.f15759e == null && cVarM17538h0.f15760f == null) {
            return null;
        }
        return cVarM17538h0.f15756b ? m17543j0(viewGroup, c3905v, cVarM17538h0.f15757c, c3905v2, cVarM17538h0.f15758d) : m17546l0(viewGroup, c3905v, cVarM17538h0.f15757c, c3905v2, cVarM17538h0.f15758d);
    }
}
