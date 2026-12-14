package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import io.sentry.C6981N0;
import io.sentry.C7415e4;
import io.sentry.InterfaceC6980N;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7483k0;
import io.sentry.android.core.AbstractC7205k0;
import io.sentry.android.core.C7133e0;
import io.sentry.android.core.C7207l0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC7193r;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.sentry.android.core.performance.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7223h extends AbstractC7216a {

    /* JADX INFO: renamed from: v */
    private static volatile C7223h f28386v;

    /* JADX INFO: renamed from: u */
    private static long f28385u = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: w */
    public static final C7678a f28387w = new C7678a();

    /* JADX INFO: renamed from: a */
    private a f28388a = a.UNKNOWN;

    /* JADX INFO: renamed from: n */
    private InterfaceC7483k0 f28395n = null;

    /* JADX INFO: renamed from: o */
    private InterfaceC6980N f28396o = null;

    /* JADX INFO: renamed from: p */
    private C7415e4 f28397p = null;

    /* JADX INFO: renamed from: q */
    private boolean f28398q = false;

    /* JADX INFO: renamed from: r */
    private boolean f28399r = true;

    /* JADX INFO: renamed from: s */
    private final AtomicInteger f28400s = new AtomicInteger();

    /* JADX INFO: renamed from: t */
    private final AtomicBoolean f28401t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private final C7224i f28390c = new C7224i();

    /* JADX INFO: renamed from: d */
    private final C7224i f28391d = new C7224i();

    /* JADX INFO: renamed from: e */
    private final C7224i f28392e = new C7224i();

    /* JADX INFO: renamed from: f */
    private final Map f28393f = new HashMap();

    /* JADX INFO: renamed from: i */
    private final List f28394i = new ArrayList();

    /* JADX INFO: renamed from: b */
    private boolean f28389b = AbstractC7205k0.m31360s();

    /* JADX INFO: renamed from: io.sentry.android.core.performance.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        UNKNOWN,
        COLD,
        WARM
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31400a(C7223h c7223h) {
        if (c7223h.f28400s.get() == 0) {
            c7223h.f28389b = false;
            InterfaceC7483k0 interfaceC7483k0 = c7223h.f28395n;
            if (interfaceC7483k0 != null && interfaceC7483k0.isRunning()) {
                c7223h.f28395n.close();
                c7223h.f28395n = null;
            }
            InterfaceC6980N interfaceC6980N = c7223h.f28396o;
            if (interfaceC6980N == null || !interfaceC6980N.isRunning()) {
                return;
            }
            c7223h.f28396o.mo30533a(true);
            c7223h.f28396o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m31404f() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.g
            @Override // java.lang.Runnable
            public final void run() {
                C7223h.m31400a(this.f28384a);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public static C7223h m31405q() {
        if (f28386v == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = f28387w.m33360a();
            try {
                if (f28386v == null) {
                    f28386v = new C7223h();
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
        return f28386v;
    }

    /* JADX INFO: renamed from: e */
    public void m31406e(C7218c c7218c) {
        this.f28394i.add(c7218c);
    }

    /* JADX INFO: renamed from: g */
    public C7224i m31407g() {
        C7224i c7224i = new C7224i();
        c7224i.m31442s("Process Initialization", this.f28390c.m31433j(), this.f28390c.m31435l(), f28385u);
        return c7224i;
    }

    /* JADX INFO: renamed from: h */
    public List m31408h() {
        ArrayList arrayList = new ArrayList(this.f28394i);
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC6980N m31409i() {
        return this.f28396o;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC7483k0 m31410j() {
        return this.f28395n;
    }

    /* JADX INFO: renamed from: k */
    public C7415e4 m31411k() {
        return this.f28397p;
    }

    /* JADX INFO: renamed from: l */
    public C7224i m31412l() {
        return this.f28390c;
    }

    /* JADX INFO: renamed from: m */
    public C7224i m31413m(SentryAndroidOptions sentryAndroidOptions) {
        if (this.f28388a != a.UNKNOWN && this.f28389b) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                C7224i c7224iM31412l = m31412l();
                if (c7224iM31412l.m31438o() && c7224iM31412l.m31428c() <= TimeUnit.MINUTES.toMillis(1L)) {
                    return c7224iM31412l;
                }
            }
            C7224i c7224iM31417r = m31417r();
            if (c7224iM31417r.m31438o() && c7224iM31417r.m31428c() <= TimeUnit.MINUTES.toMillis(1L)) {
                return c7224iM31417r;
            }
        }
        return new C7224i();
    }

    /* JADX INFO: renamed from: n */
    public a m31414n() {
        return this.f28388a;
    }

    /* JADX INFO: renamed from: o */
    public C7224i m31415o() {
        return this.f28392e;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C7207l0.m31369c().m31372d(activity);
        if (this.f28400s.incrementAndGet() == 1 && !this.f28401t.get()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jM31435l = jUptimeMillis - this.f28390c.m31435l();
            if (!this.f28389b || jM31435l > TimeUnit.MINUTES.toMillis(1L)) {
                this.f28388a = a.WARM;
                this.f28399r = true;
                this.f28390c.m31440q();
                this.f28390c.m31443t();
                this.f28390c.m31441r(jUptimeMillis);
                f28385u = jUptimeMillis;
                this.f28393f.clear();
                this.f28392e.m31440q();
            } else {
                this.f28388a = bundle == null ? a.COLD : a.WARM;
            }
        }
        this.f28389b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C7207l0.m31369c().m31370a(activity);
        if (this.f28400s.decrementAndGet() != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.f28389b = false;
        this.f28399r = true;
        this.f28401t.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C7207l0.m31369c().m31370a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C7207l0.m31369c().m31372d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C7207l0.m31369c().m31372d(activity);
        if (this.f28401t.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            ViewTreeObserverOnDrawListenerC7193r.m31325d(activity, new Runnable() { // from class: io.sentry.android.core.performance.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28382a.m31420u();
                }
            }, new C7133e0(C6981N0.m30595e()));
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28383a.m31420u();
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C7207l0.m31369c().m31370a(activity);
    }

    /* JADX INFO: renamed from: p */
    public List m31416p() {
        ArrayList arrayList = new ArrayList(this.f28393f.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public C7224i m31417r() {
        return this.f28391d;
    }

    /* JADX INFO: renamed from: s */
    public boolean m31418s() {
        return this.f28389b;
    }

    /* JADX INFO: renamed from: t */
    public void m31419t() {
        this.f28399r = false;
        this.f28393f.clear();
        this.f28394i.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: u */
    public synchronized void m31420u() {
        if (!this.f28401t.getAndSet(true)) {
            C7223h c7223hM31405q = m31405q();
            c7223hM31405q.m31417r().m31444u();
            c7223hM31405q.m31412l().m31444u();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m31421v(Application application) {
        if (this.f28398q) {
            return;
        }
        boolean z10 = true;
        this.f28398q = true;
        if (!this.f28389b && !AbstractC7205k0.m31360s()) {
            z10 = false;
        }
        this.f28389b = z10;
        application.registerActivityLifecycleCallbacks(f28386v);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f28381a.m31404f();
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public void m31422w(InterfaceC6980N interfaceC6980N) {
        this.f28396o = interfaceC6980N;
    }

    /* JADX INFO: renamed from: x */
    public void m31423x(InterfaceC7483k0 interfaceC7483k0) {
        this.f28395n = interfaceC7483k0;
    }

    /* JADX INFO: renamed from: y */
    public void m31424y(C7415e4 c7415e4) {
        this.f28397p = c7415e4;
    }

    /* JADX INFO: renamed from: z */
    public boolean m31425z() {
        return this.f28399r && this.f28389b;
    }
}
