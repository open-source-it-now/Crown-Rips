package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3885b extends AbstractC3894k {

    /* JADX INFO: renamed from: T */
    private static final String[] f15761T = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: U */
    private static final Property f15762U = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: V */
    private static final Property f15763V = new b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: W */
    private static final Property f15764W = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: X */
    private static final Property f15765X = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: Y */
    private static final Property f15766Y = new e(PointF.class, "position");

    /* JADX INFO: renamed from: Z */
    private static final C3892i f15767Z = new C3892i();

    /* JADX INFO: renamed from: S */
    private boolean f15768S = false;

    /* JADX INFO: renamed from: androidx.transition.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m17571c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m17570a(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            AbstractC3908y.m17669d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            AbstractC3908y.m17669d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            AbstractC3908y.m17669d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ i f15769a;
        private final i mViewBounds;

        f(i iVar) {
            this.f15769a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g extends AnimatorListenerAdapter implements AbstractC3894k.f {

        /* JADX INFO: renamed from: a */
        private final View f15771a;

        /* JADX INFO: renamed from: b */
        private final Rect f15772b;

        /* JADX INFO: renamed from: c */
        private final boolean f15773c;

        /* JADX INFO: renamed from: d */
        private final Rect f15774d;

        /* JADX INFO: renamed from: e */
        private final boolean f15775e;

        /* JADX INFO: renamed from: f */
        private final int f15776f;

        /* JADX INFO: renamed from: g */
        private final int f15777g;

        /* JADX INFO: renamed from: h */
        private final int f15778h;

        /* JADX INFO: renamed from: i */
        private final int f15779i;

        /* JADX INFO: renamed from: j */
        private final int f15780j;

        /* JADX INFO: renamed from: k */
        private final int f15781k;

        /* JADX INFO: renamed from: l */
        private final int f15782l;

        /* JADX INFO: renamed from: m */
        private final int f15783m;

        /* JADX INFO: renamed from: n */
        private boolean f15784n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f15771a = view;
            this.f15772b = rect;
            this.f15773c = z10;
            this.f15774d = rect2;
            this.f15775e = z11;
            this.f15776f = i10;
            this.f15777g = i11;
            this.f15778h = i12;
            this.f15779i = i13;
            this.f15780j = i14;
            this.f15781k = i15;
            this.f15782l = i16;
            this.f15783m = i17;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
            this.f15771a.setTag(AbstractC3891h.f15816b, this.f15771a.getClipBounds());
            this.f15771a.setClipBounds(this.f15775e ? null : this.f15774d);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
            this.f15784n = true;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
            Rect rect = (Rect) this.f15771a.getTag(AbstractC3891h.f15816b);
            this.f15771a.setTag(AbstractC3891h.f15816b, null);
            this.f15771a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f15784n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f15773c) {
                    rect = this.f15772b;
                }
            } else if (!this.f15775e) {
                rect = this.f15774d;
            }
            this.f15771a.setClipBounds(rect);
            if (z10) {
                AbstractC3908y.m17669d(this.f15771a, this.f15776f, this.f15777g, this.f15778h, this.f15779i);
            } else {
                AbstractC3908y.m17669d(this.f15771a, this.f15780j, this.f15781k, this.f15782l, this.f15783m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f15778h - this.f15776f, this.f15782l - this.f15780j);
            int iMax2 = Math.max(this.f15779i - this.f15777g, this.f15783m - this.f15781k);
            int i10 = z10 ? this.f15780j : this.f15776f;
            int i11 = z10 ? this.f15781k : this.f15777g;
            AbstractC3908y.m17669d(this.f15771a, i10, i11, iMax + i10, iMax2 + i11);
            this.f15771a.setClipBounds(z10 ? this.f15774d : this.f15772b);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class h extends AbstractC3900q {

        /* JADX INFO: renamed from: a */
        boolean f15785a = false;

        /* JADX INFO: renamed from: b */
        final ViewGroup f15786b;

        h(ViewGroup viewGroup) {
            this.f15786b = viewGroup;
        }

        @Override // androidx.transition.AbstractC3900q, androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
            AbstractC3907x.m17663a(this.f15786b, false);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            if (!this.f15785a) {
                AbstractC3907x.m17663a(this.f15786b, false);
            }
            abstractC3894k.mo17607T(this);
        }

        @Override // androidx.transition.AbstractC3900q, androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
            AbstractC3907x.m17663a(this.f15786b, false);
            this.f15785a = true;
        }

        @Override // androidx.transition.AbstractC3900q, androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
            AbstractC3907x.m17663a(this.f15786b, true);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i {

        /* JADX INFO: renamed from: a */
        private int f15787a;

        /* JADX INFO: renamed from: b */
        private int f15788b;

        /* JADX INFO: renamed from: c */
        private int f15789c;

        /* JADX INFO: renamed from: d */
        private int f15790d;

        /* JADX INFO: renamed from: e */
        private final View f15791e;

        /* JADX INFO: renamed from: f */
        private int f15792f;

        /* JADX INFO: renamed from: g */
        private int f15793g;

        i(View view) {
            this.f15791e = view;
        }

        /* JADX INFO: renamed from: b */
        private void m17569b() {
            AbstractC3908y.m17669d(this.f15791e, this.f15787a, this.f15788b, this.f15789c, this.f15790d);
            this.f15792f = 0;
            this.f15793g = 0;
        }

        /* JADX INFO: renamed from: a */
        void m17570a(PointF pointF) {
            this.f15789c = Math.round(pointF.x);
            this.f15790d = Math.round(pointF.y);
            int i10 = this.f15793g + 1;
            this.f15793g = i10;
            if (this.f15792f == i10) {
                m17569b();
            }
        }

        /* JADX INFO: renamed from: c */
        void m17571c(PointF pointF) {
            this.f15787a = Math.round(pointF.x);
            this.f15788b = Math.round(pointF.y);
            int i10 = this.f15792f + 1;
            this.f15792f = i10;
            if (i10 == this.f15793g) {
                m17569b();
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m17558g0(C3905v c3905v) {
        View view = c3905v.f15889b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c3905v.f15888a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c3905v.f15888a.put("android:changeBounds:parent", c3905v.f15889b.getParent());
        if (this.f15768S) {
            c3905v.f15888a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: F */
    public String[] mo17539F() {
        return f15761T;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: f */
    public void mo17541f(C3905v c3905v) {
        m17558g0(c3905v);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: k */
    public void mo17544k(C3905v c3905v) {
        Rect rect;
        m17558g0(c3905v);
        if (!this.f15768S || (rect = (Rect) c3905v.f15889b.getTag(AbstractC3891h.f15816b)) == null) {
            return;
        }
        c3905v.f15888a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: o */
    public Animator mo17548o(ViewGroup viewGroup, C3905v c3905v, C3905v c3905v2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorM17661c;
        if (c3905v == null || c3905v2 == null) {
            return null;
        }
        Map map = c3905v.f15888a;
        Map map2 = c3905v2.f15888a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = c3905v2.f15889b;
        Rect rect2 = (Rect) c3905v.f15888a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c3905v2.f15888a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) c3905v.f15888a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c3905v2.f15888a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        int i24 = i10;
        if (i24 <= 0) {
            return null;
        }
        if (this.f15768S) {
            AbstractC3908y.m17669d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorM17579a = (i12 == i13 && i14 == i15) ? null : AbstractC3889f.m17579a(view, f15766Y, m17633w().mo17581a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            int i25 = rect5 == null ? 1 : i11;
            Rect rect6 = i25 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f15767Z, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, i25, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                mo17613a(gVar);
            }
            animatorM17661c = AbstractC3904u.m17661c(objectAnimatorM17579a, objectAnimatorOfObject);
        } else {
            AbstractC3908y.m17669d(view, i12, i14, i16, i18);
            if (i24 != 2) {
                animatorM17661c = (i12 == i13 && i14 == i15) ? AbstractC3889f.m17579a(view, f15764W, m17633w().mo17581a(i16, i18, i17, i19)) : AbstractC3889f.m17579a(view, f15765X, m17633w().mo17581a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorM17661c = AbstractC3889f.m17579a(view, f15766Y, m17633w().mo17581a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorM17579a2 = AbstractC3889f.m17579a(iVar, f15762U, m17633w().mo17581a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorM17579a3 = AbstractC3889f.m17579a(iVar, f15763V, m17633w().mo17581a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM17579a2, objectAnimatorM17579a3);
                animatorSet.addListener(new f(iVar));
                animatorM17661c = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            AbstractC3907x.m17663a(viewGroup4, true);
            m17635y().mo17613a(new h(viewGroup4));
        }
        return animatorM17661c;
    }
}
