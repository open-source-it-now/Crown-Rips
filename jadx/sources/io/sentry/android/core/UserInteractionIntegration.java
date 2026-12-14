package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3752m;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.internal.gestures.C7150h;
import io.sentry.android.core.internal.gestures.GestureDetectorOnGestureListenerC7149g;
import io.sentry.android.core.internal.gestures.WindowCallbackC7144b;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7699s;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class UserInteractionIntegration implements InterfaceC7527p0, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private final Application f28058a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7046a0 f28059b;

    /* JADX INFO: renamed from: c */
    private SentryAndroidOptions f28060c;

    /* JADX INFO: renamed from: d */
    private final boolean f28061d;

    /* JADX INFO: renamed from: e */
    private final boolean f28062e;

    public UserInteractionIntegration(Application application, C7699s c7699s) {
        this.f28058a = (Application) AbstractC7706w.m33458c(application, "Application is required");
        this.f28061d = c7699s.m33425d("androidx.core.view.GestureDetectorCompat", this.f28060c);
        this.f28062e = c7699s.m33425d("androidx.lifecycle.Lifecycle", this.f28060c);
    }

    /* JADX INFO: renamed from: c */
    private void m31045c(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f28060c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.f28059b == null || this.f28060c == null) {
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback == null) {
            callback = new WindowCallbackC7144b();
        }
        if (callback instanceof C7150h) {
            return;
        }
        window.setCallback(new C7150h(callback, activity, new GestureDetectorOnGestureListenerC7149g(activity, this.f28059b, this.f28060c), this.f28060c));
    }

    /* JADX INFO: renamed from: g */
    private void m31046g(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f28060c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "Window was null in stopTracking", new Object[0]);
                return;
            }
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C7150h) {
            C7150h c7150h = (C7150h) callback;
            c7150h.m31193c();
            if (c7150h.m31192a() instanceof WindowCallbackC7144b) {
                window.setCallback(null);
            } else {
                window.setCallback(c7150h.m31192a());
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f28058a.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f28060c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        this.f28060c = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f28059b = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        boolean z10 = this.f28060c.isEnableUserInteractionBreadcrumbs() || this.f28060c.isEnableUserInteractionTracing();
        ILogger logger = this.f28060c.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z10));
        if (z10) {
            if (!this.f28061d) {
                c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "androidx.core is not available, UserInteractionIntegration won't be installed", new Object[0]);
                return;
            }
            this.f28058a.registerActivityLifecycleCallbacks(this);
            this.f28060c.getLogger().mo30530c(enumC7422f3, "UserInteractionIntegration installed.", new Object[0]);
            AbstractC7691n.m33412a("UserInteraction");
            if (this.f28062e) {
                Activity activityM31371b = C7207l0.m31369c().m31371b();
                if ((activityM31371b instanceof InterfaceC3752m) && ((InterfaceC3752m) activityM31371b).getLifecycle().mo16259b() == AbstractC3745f.b.RESUMED) {
                    m31045c(activityM31371b);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m31046g(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m31045c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
