package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ActivityBreadcrumbsIntegration implements InterfaceC7527p0, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private final Application f27836a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7046a0 f27837b;

    /* JADX INFO: renamed from: c */
    private boolean f27838c;

    /* JADX INFO: renamed from: d */
    private final C7678a f27839d = new C7678a();

    public ActivityBreadcrumbsIntegration(Application application) {
        this.f27836a = (Application) AbstractC7706w.m33458c(application, "Application is required");
    }

    /* JADX INFO: renamed from: c */
    private void m30853c(Activity activity, String str) {
        if (this.f27837b == null) {
            return;
        }
        C7410e c7410e = new C7410e();
        c7410e.m32103C("navigation");
        c7410e.m32116x("state", str);
        c7410e.m32116x("screen", m30854g(activity));
        c7410e.m32115w("ui.lifecycle");
        c7410e.m32117y(EnumC7422f3.INFO);
        C6950H c6950h = new C6950H();
        c6950h.m30447k("android:activity", activity);
        this.f27837b.mo30555f(c7410e, c6950h);
    }

    /* JADX INFO: renamed from: g */
    private String m30854g(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f27838c) {
            this.f27836a.unregisterActivityLifecycleCallbacks(this);
            InterfaceC7046a0 interfaceC7046a0 = this.f27837b;
            if (interfaceC7046a0 != null) {
                interfaceC7046a0.mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27837b = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        this.f27838c = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = c7725w3.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f27838c));
        if (this.f27838c) {
            this.f27836a.registerActivityLifecycleCallbacks(this);
            c7725w3.getLogger().mo30530c(enumC7422f3, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            AbstractC7691n.m33412a("ActivityBreadcrumbs");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "created");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "destroyed");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "paused");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "resumed");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "saveInstanceState");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "started");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27839d.m33360a();
        try {
            m30853c(activity, "stopped");
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
