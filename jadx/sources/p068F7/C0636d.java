package p068F7;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import expo.modules.splashscreen.SplashScreenOptions;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p120K.AbstractC1164p;
import p120K.C1155g;
import p120K.C1167s;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: F7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0636d {

    /* JADX INFO: renamed from: c */
    private static boolean f2155c;

    /* JADX INFO: renamed from: d */
    private static C1155g f2156d;

    /* JADX INFO: renamed from: a */
    public static final C0636d f2153a = new C0636d();

    /* JADX INFO: renamed from: b */
    private static boolean f2154b = true;

    /* JADX INFO: renamed from: e */
    private static final ReactMarker.MarkerListener f2157e = new ReactMarker.MarkerListener() { // from class: F7.a
        @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
        public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i10) {
            C0636d.m2583i(reactMarkerConstants, str, i10);
        }
    };

    /* JADX INFO: renamed from: F7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f2158a;

        a(View view) {
            this.f2158a = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (C0636d.f2154b) {
                return false;
            }
            this.f2158a.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* JADX INFO: renamed from: F7.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f2159a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Application f2160b;

        b(Activity activity, Application application) {
            this.f2159a = activity;
            this.f2160b = application;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.m34617b(activity, this.f2159a)) {
                Activity activity2 = this.f2159a;
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    activity2.getSplashScreen().clearOnExitAnimationListener();
                    C8208m.m35233b(Unit.f30640a);
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                this.f2160b.unregisterActivityLifecycleCallbacks(this);
            }
        }
    }

    private C0636d() {
    }

    /* JADX INFO: renamed from: e */
    private final void m2579e(SplashScreenOptions splashScreenOptions) {
        if (f2156d == null) {
            return;
        }
        final long duration = splashScreenOptions.getDuration();
        C1155g c1155g = f2156d;
        if (c1155g == null) {
            Intrinsics.m34635t("splashScreen");
            c1155g = null;
        }
        c1155g.m4350c(new C1155g.e() { // from class: F7.b
            @Override // p120K.C1155g.e
            /* JADX INFO: renamed from: a */
            public final void mo2574a(C1167s c1167s) {
                C0636d.m2581g(duration, c1167s);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ void m2580f(C0636d c0636d, SplashScreenOptions splashScreenOptions, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            splashScreenOptions = new SplashScreenOptions();
        }
        c0636d.m2579e(splashScreenOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m2581g(long j10, final C1167s splashScreenViewProvider) {
        Intrinsics.checkNotNullParameter(splashScreenViewProvider, "splashScreenViewProvider");
        final View viewM4377a = splashScreenViewProvider.m4377a();
        viewM4377a.animate().setDuration(j10).alpha(0.0f).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: F7.c
            @Override // java.lang.Runnable
            public final void run() {
                C0636d.m2582h(splashScreenViewProvider, viewM4377a);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m2582h(C1167s c1167s, View view) {
        if (Build.VERSION.SDK_INT < 31) {
            c1167s.m4378b();
        } else {
            Intrinsics.m34620e(view, "null cannot be cast to non-null type android.window.SplashScreenView");
            AbstractC1164p.m4375a(view).remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m2583i(ReactMarkerConstants name, String str, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name != ReactMarkerConstants.CONTENT_APPEARED || f2155c) {
            return;
        }
        f2153a.m2584j();
    }

    /* JADX INFO: renamed from: j */
    public final void m2584j() {
        f2154b = false;
    }

    /* JADX INFO: renamed from: k */
    public final void m2585k(Activity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
        f2156d = C1155g.f3782b.m4351a(mainActivity);
        ReactMarker.addListener(f2157e);
        View viewFindViewById = mainActivity.findViewById(R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a(viewFindViewById));
        m2580f(this, null, 1, null);
        int i10 = Build.VERSION.SDK_INT;
        if (31 > i10 || i10 >= 34) {
            return;
        }
        Application application = mainActivity.getApplication();
        application.registerActivityLifecycleCallbacks(new b(mainActivity, application));
    }

    /* JADX INFO: renamed from: l */
    public final void m2586l(boolean z10) {
        f2155c = z10;
    }

    /* JADX INFO: renamed from: m */
    public final void m2587m(SplashScreenOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        m2579e(options);
    }

    /* JADX INFO: renamed from: n */
    public final void m2588n() {
        ReactMarker.removeListener(f2157e);
    }
}
