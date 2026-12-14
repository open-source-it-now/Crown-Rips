package p120K;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.window.SplashScreenView;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: K.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1167s {

    /* JADX INFO: renamed from: a */
    private final b f3804a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        private final Activity f3806a;

        /* JADX INFO: renamed from: b */
        private final Lazy f3807b;

        public b(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f3806a = activity;
            this.f3807b = AbstractC8202g.m35228a(new Function0() { // from class: K.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1167s.b.m4386b(this.f3803a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final ViewGroup m4386b(b bVar) {
            View viewInflate = View.inflate(bVar.f3806a, AbstractC1154f.f3781a, null);
            Intrinsics.m34620e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewInflate;
        }

        /* JADX INFO: renamed from: f */
        private final ViewGroup m4387f() {
            return (ViewGroup) this.f3807b.getValue();
        }

        /* JADX INFO: renamed from: c */
        public void mo4379c() {
            View rootView = ((ViewGroup) this.f3806a.findViewById(R.id.content)).getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                viewGroup.addView(m4387f());
            }
        }

        /* JADX INFO: renamed from: d */
        public final Activity m4388d() {
            return this.f3806a;
        }

        /* JADX INFO: renamed from: e */
        public ViewGroup mo4380e() {
            return m4387f();
        }

        /* JADX INFO: renamed from: g */
        public void mo4381g() {
            ViewParent parent = mo4380e().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(mo4380e());
            }
        }
    }

    public C1167s(Activity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        b aVar = Build.VERSION.SDK_INT >= 31 ? new a(ctx) : new b(ctx);
        aVar.mo4379c();
        this.f3804a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final View m4377a() {
        return this.f3804a.mo4380e();
    }

    /* JADX INFO: renamed from: b */
    public final void m4378b() {
        this.f3804a.mo4381g();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1167s(SplashScreenView platformView, Activity ctx) {
        this(ctx);
        Intrinsics.checkNotNullParameter(platformView, "platformView");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        b bVar = this.f3804a;
        Intrinsics.m34620e(bVar, "null cannot be cast to non-null type androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl31");
        ((a) bVar).m4384j(platformView);
    }

    /* JADX INFO: renamed from: K.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends b {

        /* JADX INFO: renamed from: c */
        public SplashScreenView f3805c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // p120K.C1167s.b
        /* JADX INFO: renamed from: g */
        public void mo4381g() {
            m4382h().remove();
            if (Build.VERSION.SDK_INT < 33) {
                Resources.Theme theme = m4388d().getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
                View decorView = m4388d().getWindow().getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
                C1170v.m4392b(theme, decorView, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: h */
        public final SplashScreenView m4382h() {
            SplashScreenView splashScreenView = this.f3805c;
            if (splashScreenView != null) {
                return splashScreenView;
            }
            Intrinsics.m34635t("platformView");
            return null;
        }

        @Override // p120K.C1167s.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SplashScreenView mo4380e() {
            return m4382h();
        }

        /* JADX INFO: renamed from: j */
        public final void m4384j(SplashScreenView splashScreenView) {
            Intrinsics.checkNotNullParameter(splashScreenView, "<set-?>");
            this.f3805c = splashScreenView;
        }

        @Override // p120K.C1167s.b
        /* JADX INFO: renamed from: c */
        public void mo4379c() {
        }
    }
}
