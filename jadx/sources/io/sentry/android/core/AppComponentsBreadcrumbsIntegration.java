package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.internal.util.AbstractC7190o;
import io.sentry.android.core.internal.util.C7181f;
import io.sentry.android.core.internal.util.C7189n;
import io.sentry.protocol.C7552e;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import java.io.Closeable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class AppComponentsBreadcrumbsIntegration implements InterfaceC7527p0, Closeable, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    private static final C6950H f27878e = new C6950H();

    /* JADX INFO: renamed from: a */
    private final Context f27879a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7046a0 f27880b;

    /* JADX INFO: renamed from: c */
    private SentryAndroidOptions f27881c;

    /* JADX INFO: renamed from: d */
    private final C7189n f27882d = new C7189n(C7181f.m31303b(), 60000, 0);

    public AppComponentsBreadcrumbsIntegration(Context context) {
        this.f27879a = (Context) AbstractC7706w.m33458c(AbstractC7205k0.m31348g(context), "Context is required");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m30907h(long j10, Configuration configuration) {
        if (this.f27880b != null) {
            C7552e.b bVarM31321a = AbstractC7190o.m31321a(this.f27879a.getResources().getConfiguration().orientation);
            String lowerCase = bVarM31321a != null ? bVarM31321a.name().toLowerCase(Locale.ROOT) : "undefined";
            C7410e c7410e = new C7410e(j10);
            c7410e.m32103C("navigation");
            c7410e.m32115w("device.orientation");
            c7410e.m32116x("position", lowerCase);
            c7410e.m32117y(EnumC7422f3.INFO);
            C6950H c6950h = new C6950H();
            c6950h.m30447k("android:configuration", configuration);
            this.f27880b.mo30555f(c7410e, c6950h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m30908j(long j10, int i10) {
        if (this.f27880b != null) {
            C7410e c7410e = new C7410e(j10);
            c7410e.m32103C("system");
            c7410e.m32115w("device.event");
            c7410e.m32118z("Low memory");
            c7410e.m32116x("action", "LOW_MEMORY");
            c7410e.m32116x(FirebaseAnalytics.Param.LEVEL, Integer.valueOf(i10));
            c7410e.m32117y(EnumC7422f3.WARNING);
            this.f27880b.mo30555f(c7410e, f27878e);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m30909o(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f27881c;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f27881c.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f27879a.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f27881c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30528a(EnumC7422f3.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f27881c;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().mo30530c(EnumC7422f3.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        this.f27880b = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27881c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f27881c.isEnableAppComponentBreadcrumbs()));
        if (this.f27881c.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f27879a.registerComponentCallbacks(this);
                c7725w3.getLogger().mo30530c(enumC7422f3, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                AbstractC7691n.m33412a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f27881c.setEnableAppComponentBreadcrumbs(false);
                c7725w3.getLogger().mo30528a(EnumC7422f3.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(final Configuration configuration) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m30909o(new Runnable() { // from class: io.sentry.android.core.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f28066a.m30907h(jCurrentTimeMillis, configuration);
            }
        });
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(final int i10) {
        if (i10 >= 40 && !this.f27882d.m31320a()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            m30909o(new Runnable() { // from class: io.sentry.android.core.Y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28085a.m30908j(jCurrentTimeMillis, i10);
                }
            });
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
