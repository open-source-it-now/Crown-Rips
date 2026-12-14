package p120K;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import com.google.android.gms.common.api.Api;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: K.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1155g {

    /* JADX INFO: renamed from: b */
    public static final a f3782b = new a(null);

    /* JADX INFO: renamed from: a */
    private final b f3783a;

    /* JADX INFO: renamed from: K.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1155g m4351a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "<this>");
            C1155g c1155g = new C1155g(activity, null);
            c1155g.m4349b();
            return c1155g;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        private final Activity f3784a;

        /* JADX INFO: renamed from: b */
        private int f3785b;

        /* JADX INFO: renamed from: c */
        private Integer f3786c;

        /* JADX INFO: renamed from: d */
        private Integer f3787d;

        /* JADX INFO: renamed from: e */
        private Drawable f3788e;

        /* JADX INFO: renamed from: f */
        private boolean f3789f;

        /* JADX INFO: renamed from: g */
        private d f3790g;

        /* JADX INFO: renamed from: h */
        private e f3791h;

        /* JADX INFO: renamed from: i */
        private C1167s f3792i;

        /* JADX INFO: renamed from: K.g$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C1167s f3794b;

            a(C1167s c1167s) {
                this.f3794b = c1167s;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (view.isAttachedToWindow()) {
                    view.removeOnLayoutChangeListener(this);
                    if (!b.this.m4360h().mo4369a()) {
                        b.this.m4358d(this.f3794b);
                    } else {
                        b.this.f3792i = this.f3794b;
                    }
                }
            }
        }

        public b(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f3784a = activity;
            this.f3790g = new d() { // from class: K.h
                @Override // p120K.C1155g.d
                /* JADX INFO: renamed from: a */
                public final boolean mo4369a() {
                    return C1155g.b.m4357l();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m4355e(C1167s c1167s, e eVar) {
            c1167s.m4377a().bringToFront();
            eVar.mo2574a(c1167s);
        }

        /* JADX INFO: renamed from: f */
        private final void m4356f(View view, Drawable drawable) {
            float dimension;
            ImageView imageView = (ImageView) view.findViewById(AbstractC1153e.f3780a);
            if (this.f3789f) {
                Drawable drawableM29023b = AbstractC6628a.m29023b(imageView.getContext(), AbstractC1152d.f3779a);
                dimension = imageView.getResources().getDimension(AbstractC1151c.f3778b) * 0.6666667f;
                if (drawableM29023b != null) {
                    imageView.setBackground(new C1149a(drawableM29023b, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(AbstractC1151c.f3777a) * 0.6666667f;
            }
            imageView.setImageDrawable(new C1149a(drawable, dimension));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final boolean m4357l() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final void m4358d(final C1167s splashScreenViewProvider) {
            Intrinsics.checkNotNullParameter(splashScreenViewProvider, "splashScreenViewProvider");
            final e eVar = this.f3791h;
            if (eVar == null) {
                return;
            }
            this.f3791h = null;
            splashScreenViewProvider.m4377a().postOnAnimation(new Runnable() { // from class: K.i
                @Override // java.lang.Runnable
                public final void run() {
                    C1155g.b.m4355e(splashScreenViewProvider, eVar);
                }
            });
        }

        /* JADX INFO: renamed from: g */
        public final Activity m4359g() {
            return this.f3784a;
        }

        /* JADX INFO: renamed from: h */
        public final d m4360h() {
            return this.f3790g;
        }

        /* JADX INFO: renamed from: i */
        public void mo4361i() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.f3784a.getTheme();
            if (theme.resolveAttribute(AbstractC1150b.f3776d, typedValue, true)) {
                this.f3786c = Integer.valueOf(typedValue.resourceId);
                this.f3787d = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(AbstractC1150b.f3775c, typedValue, true)) {
                this.f3788e = AbstractC6628a.m29023b(this.f3784a, typedValue.resourceId);
            }
            if (theme.resolveAttribute(AbstractC1150b.f3774b, typedValue, true)) {
                this.f3789f = typedValue.resourceId == AbstractC1151c.f3778b;
            }
            Intrinsics.m34619d(theme);
            m4363k(theme, typedValue);
        }

        /* JADX INFO: renamed from: j */
        public void mo4362j(e exitAnimationListener) {
            Intrinsics.checkNotNullParameter(exitAnimationListener, "exitAnimationListener");
            this.f3791h = exitAnimationListener;
            C1167s c1167s = new C1167s(this.f3784a);
            Integer num = this.f3786c;
            Integer num2 = this.f3787d;
            View viewM4377a = c1167s.m4377a();
            if (num != null && num.intValue() != 0) {
                viewM4377a.setBackgroundResource(num.intValue());
            } else if (num2 != null) {
                viewM4377a.setBackgroundColor(num2.intValue());
            } else {
                viewM4377a.setBackground(this.f3784a.getWindow().getDecorView().getBackground());
            }
            Drawable drawable = this.f3788e;
            if (drawable != null) {
                m4356f(viewM4377a, drawable);
            }
            viewM4377a.addOnLayoutChangeListener(new a(c1167s));
        }

        /* JADX INFO: renamed from: k */
        protected final void m4363k(Resources.Theme currentTheme, TypedValue typedValue) {
            Intrinsics.checkNotNullParameter(currentTheme, "currentTheme");
            Intrinsics.checkNotNullParameter(typedValue, "typedValue");
            if (currentTheme.resolveAttribute(AbstractC1150b.f3773a, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f3785b = i10;
                if (i10 != 0) {
                    this.f3784a.setTheme(i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: K.g$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        boolean mo4369a();
    }

    /* JADX INFO: renamed from: K.g$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo2574a(C1167s c1167s);
    }

    public /* synthetic */ C1155g(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m4349b() {
        this.f3783a.mo4361i();
    }

    /* JADX INFO: renamed from: c */
    public final void m4350c(e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f3783a.mo4362j(listener);
    }

    private C1155g(Activity activity) {
        this.f3783a = Build.VERSION.SDK_INT >= 31 ? new c(activity) : new b(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends b {

        /* JADX INFO: renamed from: j */
        private boolean f3795j;

        /* JADX INFO: renamed from: k */
        private final ViewGroup.OnHierarchyChangeListener f3796k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f3795j = true;
            this.f3796k = new a(activity);
        }

        /* JADX INFO: renamed from: n */
        private final void m4365n() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = m4359g().getTheme();
            Window window = m4359g().getWindow();
            if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    window.clearFlags(Integer.MIN_VALUE);
                }
            }
            View decorView = window.getDecorView();
            Intrinsics.m34620e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) decorView;
            Intrinsics.m34619d(theme);
            C1170v.m4391a(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            window.setDecorFitsSystemWindows(this.f3795j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final void m4366q(c cVar, e eVar, SplashScreenView splashScreenView) {
            Intrinsics.checkNotNullParameter(splashScreenView, "splashScreenView");
            if (Build.VERSION.SDK_INT < 33) {
                cVar.m4365n();
            }
            eVar.mo2574a(new C1167s(splashScreenView, cVar.m4359g()));
        }

        @Override // p120K.C1155g.b
        /* JADX INFO: renamed from: i */
        public void mo4361i() {
            Resources.Theme theme = m4359g().getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
            m4363k(theme, new TypedValue());
            if (Build.VERSION.SDK_INT < 33) {
                View decorView = m4359g().getWindow().getDecorView();
                Intrinsics.m34620e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f3796k);
            }
        }

        @Override // p120K.C1155g.b
        /* JADX INFO: renamed from: j */
        public void mo4362j(final e exitAnimationListener) {
            Intrinsics.checkNotNullParameter(exitAnimationListener, "exitAnimationListener");
            m4359g().getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: K.n
                @Override // android.window.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                    C1155g.c.m4366q(this.f3801a, exitAnimationListener, splashScreenView);
                }
            });
        }

        /* JADX INFO: renamed from: o */
        public final boolean m4367o(SplashScreenView child) {
            Intrinsics.checkNotNullParameter(child, "child");
            WindowInsets windowInsetsBuild = new WindowInsets.Builder().build();
            Intrinsics.checkNotNullExpressionValue(windowInsetsBuild, "build(...)");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER);
            return (windowInsetsBuild == child.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        /* JADX INFO: renamed from: p */
        public final void m4368p(boolean z10) {
            this.f3795j = z10;
        }

        /* JADX INFO: renamed from: K.g$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Activity f3798b;

            a(Activity activity) {
                this.f3798b = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (AbstractC1163o.m4374a(view2)) {
                    c cVar = c.this;
                    cVar.m4368p(cVar.m4367o(AbstractC1164p.m4375a(view2)));
                    View decorView = this.f3798b.getWindow().getDecorView();
                    Intrinsics.m34620e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }
    }
}
