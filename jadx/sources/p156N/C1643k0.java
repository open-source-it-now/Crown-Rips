package p156N;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p024C.C0226e;
import p401h0.C6698a;
import p614y.AbstractC9374b;

/* JADX INFO: renamed from: N.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1643k0 {

    /* JADX INFO: renamed from: a */
    private e f5405a;

    /* JADX INFO: renamed from: N.k0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        C1669x0 f5408a;

        /* JADX INFO: renamed from: b */
        private final int f5409b;

        public b(int i10) {
            this.f5409b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m6315a() {
            return this.f5409b;
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo6316b(C1643k0 c1643k0);

        /* JADX INFO: renamed from: c */
        public abstract void mo6317c(C1643k0 c1643k0);

        /* JADX INFO: renamed from: d */
        public abstract C1669x0 mo6318d(C1669x0 c1669x0, List list);

        /* JADX INFO: renamed from: e */
        public abstract a mo6319e(C1643k0 c1643k0, a aVar);
    }

    /* JADX INFO: renamed from: N.k0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends e {

        /* JADX INFO: renamed from: f */
        private static final Interpolator f5410f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g */
        private static final Interpolator f5411g = new C6698a();

        /* JADX INFO: renamed from: h */
        private static final Interpolator f5412h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i */
        private static final Interpolator f5413i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: N.k0$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            final b f5414a;

            /* JADX INFO: renamed from: b */
            private C1669x0 f5415b;

            /* JADX INFO: renamed from: N.k0$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            class C9526a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ C1643k0 f5416a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ C1669x0 f5417b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C1669x0 f5418c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ int f5419d;

                /* JADX INFO: renamed from: e */
                final /* synthetic */ View f5420e;

                C9526a(C1643k0 c1643k0, C1669x0 c1669x0, C1669x0 c1669x1, int i10, View view) {
                    this.f5416a = c1643k0;
                    this.f5417b = c1669x0;
                    this.f5418c = c1669x1;
                    this.f5419d = i10;
                    this.f5420e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f5416a.m6310e(valueAnimator.getAnimatedFraction());
                    c.m6326k(this.f5420e, c.m6330o(this.f5417b, this.f5418c, this.f5416a.m6308b(), this.f5419d), Collections.singletonList(this.f5416a));
                }
            }

            /* JADX INFO: renamed from: N.k0$c$a$b */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ C1643k0 f5422a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ View f5423b;

                b(C1643k0 c1643k0, View view) {
                    this.f5422a = c1643k0;
                    this.f5423b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f5422a.m6310e(1.0f);
                    c.m6324i(this.f5423b, this.f5422a);
                }
            }

            /* JADX INFO: renamed from: N.k0$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            class RunnableC9527c implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ View f5425a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ C1643k0 f5426b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ a f5427c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ ValueAnimator f5428d;

                RunnableC9527c(View view, C1643k0 c1643k0, a aVar, ValueAnimator valueAnimator) {
                    this.f5425a = view;
                    this.f5426b = c1643k0;
                    this.f5427c = aVar;
                    this.f5428d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m6327l(this.f5425a, this.f5426b, this.f5427c);
                    this.f5428d.start();
                }
            }

            a(View view, b bVar) {
                this.f5414a = bVar;
                C1669x0 c1669x0M6064D = AbstractC1618W.m6064D(view);
                this.f5415b = c1669x0M6064D != null ? new C1669x0.a(c1669x0M6064D).m6416a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f5415b = C1669x0.m6394x(windowInsets, view);
                    return c.m6328m(view, windowInsets);
                }
                C1669x0 c1669x0M6394x = C1669x0.m6394x(windowInsets, view);
                if (this.f5415b == null) {
                    this.f5415b = AbstractC1618W.m6064D(view);
                }
                if (this.f5415b == null) {
                    this.f5415b = c1669x0M6394x;
                    return c.m6328m(view, windowInsets);
                }
                b bVarM6329n = c.m6329n(view);
                if (bVarM6329n != null && Objects.equals(bVarM6329n.f5408a, c1669x0M6394x)) {
                    return c.m6328m(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.m6320e(c1669x0M6394x, this.f5415b, iArr, iArr2);
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.f5415b = c1669x0M6394x;
                    return c.m6328m(view, windowInsets);
                }
                C1669x0 c1669x0 = this.f5415b;
                C1643k0 c1643k0 = new C1643k0(i12, c.m6322g(i10, i11), (C1669x0.o.m6457c() & i12) != 0 ? 160L : 250L);
                c1643k0.m6310e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c1643k0.m6307a());
                a aVarM6321f = c.m6321f(c1669x0M6394x, c1669x0, i12);
                c.m6325j(view, c1643k0, c1669x0M6394x, false);
                duration.addUpdateListener(new C9526a(c1643k0, c1669x0M6394x, c1669x0, i12, view));
                duration.addListener(new b(c1643k0, view));
                ViewTreeObserverOnPreDrawListenerC1599I.m6002a(view, new RunnableC9527c(view, c1643k0, aVarM6321f, duration));
                this.f5415b = c1669x0M6394x;
                return c.m6328m(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        /* JADX INFO: renamed from: e */
        static void m6320e(C1669x0 c1669x0, C1669x0 c1669x1, int[] iArr, int[] iArr2) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                C0226e c0226eM6400f = c1669x0.m6400f(i10);
                C0226e c0226eM6400f2 = c1669x1.m6400f(i10);
                int i11 = c0226eM6400f.f886a;
                int i12 = c0226eM6400f2.f886a;
                boolean z10 = i11 > i12 || c0226eM6400f.f887b > c0226eM6400f2.f887b || c0226eM6400f.f888c > c0226eM6400f2.f888c || c0226eM6400f.f889d > c0226eM6400f2.f889d;
                if (z10 != (i11 < i12 || c0226eM6400f.f887b < c0226eM6400f2.f887b || c0226eM6400f.f888c < c0226eM6400f2.f888c || c0226eM6400f.f889d < c0226eM6400f2.f889d)) {
                    if (z10) {
                        iArr[0] = iArr[0] | i10;
                    } else {
                        iArr2[0] = iArr2[0] | i10;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: f */
        static a m6321f(C1669x0 c1669x0, C1669x0 c1669x1, int i10) {
            C0226e c0226eM6400f = c1669x0.m6400f(i10);
            C0226e c0226eM6400f2 = c1669x1.m6400f(i10);
            return new a(C0226e.m889b(Math.min(c0226eM6400f.f886a, c0226eM6400f2.f886a), Math.min(c0226eM6400f.f887b, c0226eM6400f2.f887b), Math.min(c0226eM6400f.f888c, c0226eM6400f2.f888c), Math.min(c0226eM6400f.f889d, c0226eM6400f2.f889d)), C0226e.m889b(Math.max(c0226eM6400f.f886a, c0226eM6400f2.f886a), Math.max(c0226eM6400f.f887b, c0226eM6400f2.f887b), Math.max(c0226eM6400f.f888c, c0226eM6400f2.f888c), Math.max(c0226eM6400f.f889d, c0226eM6400f2.f889d)));
        }

        /* JADX INFO: renamed from: g */
        static Interpolator m6322g(int i10, int i11) {
            if ((C1669x0.o.m6457c() & i10) != 0) {
                return f5410f;
            }
            if ((C1669x0.o.m6457c() & i11) != 0) {
                return f5411g;
            }
            if ((i10 & C1669x0.o.m6462h()) != 0) {
                return f5412h;
            }
            if ((C1669x0.o.m6462h() & i11) != 0) {
                return f5413i;
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        private static View.OnApplyWindowInsetsListener m6323h(View view, b bVar) {
            return new a(view, bVar);
        }

        /* JADX INFO: renamed from: i */
        static void m6324i(View view, C1643k0 c1643k0) {
            b bVarM6329n = m6329n(view);
            if (bVarM6329n != null) {
                bVarM6329n.mo6316b(c1643k0);
                if (bVarM6329n.m6315a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m6324i(viewGroup.getChildAt(i10), c1643k0);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        static void m6325j(View view, C1643k0 c1643k0, C1669x0 c1669x0, boolean z10) {
            b bVarM6329n = m6329n(view);
            if (bVarM6329n != null) {
                bVarM6329n.f5408a = c1669x0;
                if (!z10) {
                    bVarM6329n.mo6317c(c1643k0);
                    z10 = bVarM6329n.m6315a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m6325j(viewGroup.getChildAt(i10), c1643k0, c1669x0, z10);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        static void m6326k(View view, C1669x0 c1669x0, List list) {
            b bVarM6329n = m6329n(view);
            if (bVarM6329n != null) {
                c1669x0 = bVarM6329n.mo6318d(c1669x0, list);
                if (bVarM6329n.m6315a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m6326k(viewGroup.getChildAt(i10), c1669x0, list);
                }
            }
        }

        /* JADX INFO: renamed from: l */
        static void m6327l(View view, C1643k0 c1643k0, a aVar) {
            b bVarM6329n = m6329n(view);
            if (bVarM6329n != null) {
                bVarM6329n.mo6319e(c1643k0, aVar);
                if (bVarM6329n.m6315a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m6327l(viewGroup.getChildAt(i10), c1643k0, aVar);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        static WindowInsets m6328m(View view, WindowInsets windowInsets) {
            return view.getTag(AbstractC9374b.f35112M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: n */
        static b m6329n(View view) {
            Object tag = view.getTag(AbstractC9374b.f35117R);
            if (tag instanceof a) {
                return ((a) tag).f5414a;
            }
            return null;
        }

        /* JADX INFO: renamed from: o */
        static C1669x0 m6330o(C1669x0 c1669x0, C1669x0 c1669x1, float f10, int i10) {
            C1669x0.a aVar = new C1669x0.a(c1669x0);
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    aVar.m6417b(i11, c1669x0.m6400f(i11));
                } else {
                    C0226e c0226eM6400f = c1669x0.m6400f(i11);
                    C0226e c0226eM6400f2 = c1669x1.m6400f(i11);
                    float f11 = 1.0f - f10;
                    aVar.m6417b(i11, C1669x0.m6392n(c0226eM6400f, (int) (((double) ((c0226eM6400f.f886a - c0226eM6400f2.f886a) * f11)) + 0.5d), (int) (((double) ((c0226eM6400f.f887b - c0226eM6400f2.f887b) * f11)) + 0.5d), (int) (((double) ((c0226eM6400f.f888c - c0226eM6400f2.f888c) * f11)) + 0.5d), (int) (((double) ((c0226eM6400f.f889d - c0226eM6400f2.f889d) * f11)) + 0.5d)));
                }
            }
            return aVar.m6416a();
        }

        /* JADX INFO: renamed from: p */
        static void m6331p(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM6323h = bVar != null ? m6323h(view, bVar) : null;
            view.setTag(AbstractC9374b.f35117R, onApplyWindowInsetsListenerM6323h);
            if (view.getTag(AbstractC9374b.f35111L) == null && view.getTag(AbstractC9374b.f35112M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM6323h);
            }
        }
    }

    /* JADX INFO: renamed from: N.k0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e {

        /* JADX INFO: renamed from: a */
        private final int f5435a;

        /* JADX INFO: renamed from: b */
        private float f5436b;

        /* JADX INFO: renamed from: c */
        private final Interpolator f5437c;

        /* JADX INFO: renamed from: d */
        private final long f5438d;

        /* JADX INFO: renamed from: e */
        private float f5439e = 1.0f;

        e(int i10, Interpolator interpolator, long j10) {
            this.f5435a = i10;
            this.f5437c = interpolator;
            this.f5438d = j10;
        }

        /* JADX INFO: renamed from: a */
        public long mo6336a() {
            return this.f5438d;
        }

        /* JADX INFO: renamed from: b */
        public float mo6337b() {
            Interpolator interpolator = this.f5437c;
            return interpolator != null ? interpolator.getInterpolation(this.f5436b) : this.f5436b;
        }

        /* JADX INFO: renamed from: c */
        public int mo6338c() {
            return this.f5435a;
        }

        /* JADX INFO: renamed from: d */
        public void mo6339d(float f10) {
            this.f5436b = f10;
        }
    }

    public C1643k0(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5405a = new d(i10, interpolator, j10);
        } else {
            this.f5405a = new c(i10, interpolator, j10);
        }
    }

    /* JADX INFO: renamed from: d */
    static void m6305d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.m6335h(view, bVar);
        } else {
            c.m6331p(view, bVar);
        }
    }

    /* JADX INFO: renamed from: f */
    static C1643k0 m6306f(WindowInsetsAnimation windowInsetsAnimation) {
        return new C1643k0(windowInsetsAnimation);
    }

    /* JADX INFO: renamed from: a */
    public long m6307a() {
        return this.f5405a.mo6336a();
    }

    /* JADX INFO: renamed from: b */
    public float m6308b() {
        return this.f5405a.mo6337b();
    }

    /* JADX INFO: renamed from: c */
    public int m6309c() {
        return this.f5405a.mo6338c();
    }

    /* JADX INFO: renamed from: e */
    public void m6310e(float f10) {
        this.f5405a.mo6339d(f10);
    }

    /* JADX INFO: renamed from: N.k0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends e {

        /* JADX INFO: renamed from: f */
        private final WindowInsetsAnimation f5430f;

        /* JADX INFO: renamed from: N.k0$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a */
            private final b f5431a;

            /* JADX INFO: renamed from: b */
            private List f5432b;

            /* JADX INFO: renamed from: c */
            private ArrayList f5433c;

            /* JADX INFO: renamed from: d */
            private final HashMap f5434d;

            a(b bVar) {
                super(bVar.m6315a());
                this.f5434d = new HashMap();
                this.f5431a = bVar;
            }

            /* JADX INFO: renamed from: a */
            private C1643k0 m6340a(WindowInsetsAnimation windowInsetsAnimation) {
                C1643k0 c1643k0 = (C1643k0) this.f5434d.get(windowInsetsAnimation);
                if (c1643k0 != null) {
                    return c1643k0;
                }
                C1643k0 c1643k0M6306f = C1643k0.m6306f(windowInsetsAnimation);
                this.f5434d.put(windowInsetsAnimation, c1643k0M6306f);
                return c1643k0M6306f;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f5431a.mo6316b(m6340a(windowInsetsAnimation));
                this.f5434d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f5431a.mo6317c(m6340a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f5433c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f5433c = arrayList2;
                    this.f5432b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM6379a = AbstractC1665v0.m6379a(list.get(size));
                    C1643k0 c1643k0M6340a = m6340a(windowInsetsAnimationM6379a);
                    c1643k0M6340a.m6310e(windowInsetsAnimationM6379a.getFraction());
                    this.f5433c.add(c1643k0M6340a);
                }
                return this.f5431a.mo6318d(C1669x0.m6393w(windowInsets), this.f5432b).m6415v();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f5431a.mo6319e(m6340a(windowInsetsAnimation), a.m6311d(bounds)).m6314c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f5430f = windowInsetsAnimation;
        }

        /* JADX INFO: renamed from: e */
        public static WindowInsetsAnimation.Bounds m6332e(a aVar) {
            AbstractC1659s0.m6374a();
            return AbstractC1657r0.m6371a(aVar.m6312a().m892e(), aVar.m6313b().m892e());
        }

        /* JADX INFO: renamed from: f */
        public static C0226e m6333f(WindowInsetsAnimation.Bounds bounds) {
            return C0226e.m891d(bounds.getUpperBound());
        }

        /* JADX INFO: renamed from: g */
        public static C0226e m6334g(WindowInsetsAnimation.Bounds bounds) {
            return C0226e.m891d(bounds.getLowerBound());
        }

        /* JADX INFO: renamed from: h */
        public static void m6335h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // p156N.C1643k0.e
        /* JADX INFO: renamed from: a */
        public long mo6336a() {
            return this.f5430f.getDurationMillis();
        }

        @Override // p156N.C1643k0.e
        /* JADX INFO: renamed from: b */
        public float mo6337b() {
            return this.f5430f.getInterpolatedFraction();
        }

        @Override // p156N.C1643k0.e
        /* JADX INFO: renamed from: c */
        public int mo6338c() {
            return this.f5430f.getTypeMask();
        }

        @Override // p156N.C1643k0.e
        /* JADX INFO: renamed from: d */
        public void mo6339d(float f10) {
            this.f5430f.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(AbstractC1655q0.m6368a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: renamed from: N.k0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C0226e f5406a;

        /* JADX INFO: renamed from: b */
        private final C0226e f5407b;

        public a(C0226e c0226e, C0226e c0226e2) {
            this.f5406a = c0226e;
            this.f5407b = c0226e2;
        }

        /* JADX INFO: renamed from: d */
        public static a m6311d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        /* JADX INFO: renamed from: a */
        public C0226e m6312a() {
            return this.f5406a;
        }

        /* JADX INFO: renamed from: b */
        public C0226e m6313b() {
            return this.f5407b;
        }

        /* JADX INFO: renamed from: c */
        public WindowInsetsAnimation.Bounds m6314c() {
            return d.m6332e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f5406a + " upper=" + this.f5407b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f5406a = d.m6334g(bounds);
            this.f5407b = d.m6333f(bounds);
        }
    }

    private C1643k0(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5405a = new d(windowInsetsAnimation);
        }
    }
}
