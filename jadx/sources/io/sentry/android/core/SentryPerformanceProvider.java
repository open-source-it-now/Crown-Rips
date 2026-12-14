package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.C6926C0;
import io.sentry.C7043Z2;
import io.sentry.C7409d4;
import io.sentry.C7415e4;
import io.sentry.C7437h2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6980N;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7483k0;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.android.core.internal.util.C7183h;
import io.sentry.android.core.performance.C7223h;
import io.sentry.util.C7678a;
import io.sentry.util.runtime.InterfaceC7697a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryPerformanceProvider extends AbstractC7238v0 {

    /* JADX INFO: renamed from: f */
    private static final long f28018f = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: b */
    private Application f28019b;

    /* JADX INFO: renamed from: c */
    private final ILogger f28020c;

    /* JADX INFO: renamed from: d */
    private final C7133e0 f28021d;

    /* JADX INFO: renamed from: e */
    private final C7678a f28022e = new C7678a();

    public SentryPerformanceProvider() {
        C7245z c7245z = new C7245z();
        this.f28020c = c7245z;
        this.f28021d = new C7133e0(c7245z);
    }

    /* JADX INFO: renamed from: b */
    private void m31019b(Context context, C7437h2 c7437h2, C7223h c7223h) {
        if (!c7437h2.m32244f()) {
            this.f28020c.mo30530c(EnumC7422f3.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        C7237v c7237v = new C7237v(this.f28021d, new C7175E(context.getApplicationContext(), this.f28020c, this.f28021d), this.f28020c, c7437h2.m32241c(), c7437h2.m32242d(), new C7043Z2());
        c7223h.m31423x(null);
        c7223h.m31422w(c7237v);
        this.f28020c.mo30530c(EnumC7422f3.DEBUG, "App start continuous profiling started.", new Object[0]);
        C7725w3 c7725w3Empty = C7725w3.empty();
        c7725w3Empty.setProfileSessionSampleRate(Double.valueOf(c7437h2.m32244f() ? 1.0d : 0.0d));
        c7237v.mo30536d(c7437h2.m32239a(), new C7409d4(c7725w3Empty));
    }

    /* JADX INFO: renamed from: c */
    private void m31020c(Context context, C7437h2 c7437h2, C7223h c7223h) {
        C7415e4 c7415e4 = new C7415e4(Boolean.valueOf(c7437h2.m32250l()), c7437h2.m32243e(), Boolean.valueOf(c7437h2.m32247i()), c7437h2.m32240b());
        c7223h.m31424y(c7415e4);
        if (!c7415e4.m32124b().booleanValue() || !c7415e4.m32127e().booleanValue()) {
            this.f28020c.mo30530c(EnumC7422f3.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        C7090P c7090p = new C7090P(context, this.f28021d, new C7175E(context, this.f28020c, this.f28021d), this.f28020c, c7437h2.m32241c(), c7437h2.m32248j(), c7437h2.m32242d(), new C7043Z2());
        c7223h.m31422w(null);
        c7223h.m31423x(c7090p);
        this.f28020c.mo30530c(EnumC7422f3.DEBUG, "App start profiling started.", new Object[0]);
        c7090p.start();
    }

    /* JADX INFO: renamed from: d */
    private void m31021d(C7223h c7223h) {
        final Context context = getContext();
        if (context == null) {
            this.f28020c.mo30530c(EnumC7422f3.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return;
        }
        File file = new File((File) new C7183h().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.V0
            @Override // io.sentry.util.runtime.InterfaceC7697a.a
            public final Object run() {
                return AbstractC7078K.m30969f(context);
            }
        }), "app_start_profiling_config");
        if (file.exists() && file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    C7437h2 c7437h2 = (C7437h2) new C6926C0(C7725w3.empty()).mo30265c(bufferedReader, C7437h2.class);
                    if (c7437h2 == null) {
                        this.f28020c.mo30530c(EnumC7422f3.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                    } else if (c7437h2.m32245g() && c7437h2.m32249k()) {
                        m31019b(context, c7437h2, c7223h);
                    } else if (!c7437h2.m32248j()) {
                        this.f28020c.mo30530c(EnumC7422f3.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                    } else if (c7437h2.m32246h()) {
                        m31020c(context, c7437h2, c7223h);
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                this.f28020c.mo30529b(EnumC7422f3.ERROR, "App start profiling config file not found. ", e10);
            } catch (Throwable th3) {
                this.f28020c.mo30529b(EnumC7422f3.ERROR, "Error reading app start profiling config file. ", th3);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m31022e(Context context, C7223h c7223h) {
        c7223h.m31417r().m31441r(f28018f);
        if (this.f28021d.m31140d() >= 24) {
            c7223h.m31412l().m31441r(Process.getStartUptimeMillis());
        }
        if (context instanceof Application) {
            this.f28019b = (Application) context;
        }
        Application application = this.f28019b;
        if (application == null) {
            return;
        }
        c7223h.m31421v(application);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        C7223h c7223hM31405q = C7223h.m31405q();
        m31022e(getContext(), c7223hM31405q);
        m31021d(c7223hM31405q);
        return true;
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        InterfaceC7411e0 interfaceC7411e0M33360a = C7223h.f28387w.m33360a();
        try {
            InterfaceC7483k0 interfaceC7483k0M31410j = C7223h.m31405q().m31410j();
            if (interfaceC7483k0M31410j != null) {
                interfaceC7483k0M31410j.close();
            }
            InterfaceC6980N interfaceC6980NM31409i = C7223h.m31405q().m31409i();
            if (interfaceC6980NM31409i != null) {
                interfaceC6980NM31409i.mo30533a(true);
            }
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
