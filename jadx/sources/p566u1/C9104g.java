package p566u1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C4322M;
import com.facebook.EnumC4334Z;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p366e3.C6105A;
import p366e3.C6114J;
import p366e3.C6124U;
import p366e3.C6149s;
import p366e3.C6153w;
import p415i1.C6821p;
import p428j1.C7744b;
import p455l1.C8148e;
import p542s1.C8925s;
import p616y1.C9381e;

/* JADX INFO: renamed from: u1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9104g {

    /* JADX INFO: renamed from: a */
    public static final C9104g f34222a = new C9104g();

    /* JADX INFO: renamed from: b */
    private static final String f34223b;

    /* JADX INFO: renamed from: c */
    private static final ScheduledExecutorService f34224c;

    /* JADX INFO: renamed from: d */
    private static final ScheduledExecutorService f34225d;

    /* JADX INFO: renamed from: e */
    private static volatile ScheduledFuture f34226e;

    /* JADX INFO: renamed from: f */
    private static final Object f34227f;

    /* JADX INFO: renamed from: g */
    private static final AtomicInteger f34228g;

    /* JADX INFO: renamed from: h */
    private static volatile C9111n f34229h;

    /* JADX INFO: renamed from: i */
    private static final AtomicBoolean f34230i;

    /* JADX INFO: renamed from: j */
    private static String f34231j;

    /* JADX INFO: renamed from: k */
    private static long f34232k;

    /* JADX INFO: renamed from: l */
    private static int f34233l;

    /* JADX INFO: renamed from: m */
    private static WeakReference f34234m;

    /* JADX INFO: renamed from: n */
    private static String f34235n;

    /* JADX INFO: renamed from: u1.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivityCreated");
            C9105h.m39156a();
            C9104g.m39146q(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivityDestroyed");
            C9104g.f34222a.m39148s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivityPaused");
            C9105h.m39156a();
            C9104g.f34222a.m39149t(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivityResumed");
            C9105h.m39156a();
            C9104g.m39152w(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C9104g.f34233l++;
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C9104g.f34223b, "onActivityStopped");
            C6821p.f27062b.m29842h();
            C9104g.f34233l--;
        }
    }

    static {
        String canonicalName = C9104g.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f34223b = canonicalName;
        f34224c = Executors.newSingleThreadScheduledExecutor();
        f34225d = Executors.newSingleThreadScheduledExecutor();
        f34227f = new Object();
        f34228g = new AtomicInteger(0);
        f34230i = new AtomicBoolean(false);
    }

    private C9104g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m39129A(boolean z10) {
        if (z10) {
            C8148e.m35102f();
        } else {
            C8148e.m35101e();
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m39141l() {
        ScheduledFuture scheduledFuture;
        synchronized (f34227f) {
            try {
                if (f34226e != null && (scheduledFuture = f34226e) != null) {
                    scheduledFuture.cancel(false);
                }
                f34226e = null;
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static final Activity m39142m() {
        WeakReference weakReference = f34234m;
        if (weakReference == null || weakReference == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    /* JADX INFO: renamed from: n */
    public static final UUID m39143n() {
        C9111n c9111n;
        if (f34229h == null || (c9111n = f34229h) == null) {
            return null;
        }
        return c9111n.m39198d();
    }

    /* JADX INFO: renamed from: o */
    private final int m39144o() {
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        return c6153wM25899f == null ? C9109l.m39191a() : c6153wM25899f.m26359w();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m39145p() {
        return f34233l == 0;
    }

    /* JADX INFO: renamed from: q */
    public static final void m39146q(Activity activity) {
        f34224c.execute(new Runnable() { // from class: u1.e
            @Override // java.lang.Runnable
            public final void run() {
                C9104g.m39147r();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m39147r() {
        if (f34229h == null) {
            f34229h = C9111n.f34257g.m39209b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m39148s(Activity activity) {
        C8148e.m35106j(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final void m39149t(Activity activity) {
        AtomicInteger atomicInteger = f34228g;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(f34223b, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        m39141l();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strM26122u = C6124U.m26122u(activity);
        C8148e.m35107k(activity);
        f34224c.execute(new Runnable() { // from class: u1.d
            @Override // java.lang.Runnable
            public final void run() {
                C9104g.m39150u(jCurrentTimeMillis, strM26122u);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m39150u(final long j10, final String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        if (f34229h == null) {
            f34229h = new C9111n(Long.valueOf(j10), null, null, 4, null);
        }
        C9111n c9111n = f34229h;
        if (c9111n != null) {
            c9111n.m39205k(Long.valueOf(j10));
        }
        if (f34228g.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: u1.f
                @Override // java.lang.Runnable
                public final void run() {
                    C9104g.m39151v(j10, activityName);
                }
            };
            synchronized (f34227f) {
                f34226e = f34224c.schedule(runnable, f34222a.m39144o(), TimeUnit.SECONDS);
                Unit unit = Unit.f30640a;
            }
        }
        long j11 = f34232k;
        C9108k.m39184i(activityName, j11 > 0 ? (j10 - j11) / ((long) 1000) : 0L);
        C9111n c9111n2 = f34229h;
        if (c9111n2 != null) {
            c9111n2.m39207m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final void m39151v(long j10, String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        if (f34229h == null) {
            f34229h = new C9111n(Long.valueOf(j10), null, null, 4, null);
        }
        if (f34228g.get() <= 0) {
            C9112o.m39213d(activityName, f34229h, f34231j);
            C9111n.f34257g.m39208a();
            f34229h = null;
        }
        synchronized (f34227f) {
            f34226e = null;
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m39152w(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        f34234m = new WeakReference(activity);
        f34228g.incrementAndGet();
        f34222a.m39141l();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        f34232k = jCurrentTimeMillis;
        final String strM26122u = C6124U.m26122u(activity);
        C8148e.m35108l(activity);
        C7744b.m33721d(activity);
        C9381e.m39985h(activity);
        String str = f34235n;
        if (str != null && StringsKt.m34864Q(str, "ProxyBillingActivity", false, 2, null) && !Intrinsics.m34617b(strM26122u, "ProxyBillingActivity")) {
            f34225d.execute(new Runnable() { // from class: u1.b
                @Override // java.lang.Runnable
                public final void run() {
                    C9104g.m39153x();
                }
            });
        }
        final Context applicationContext = activity.getApplicationContext();
        f34224c.execute(new Runnable() { // from class: u1.c
            @Override // java.lang.Runnable
            public final void run() {
                C9104g.m39154y(jCurrentTimeMillis, strM26122u, applicationContext);
            }
        });
        f34235n = strM26122u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final void m39153x() {
        C8925s.m38187h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final void m39154y(long j10, String activityName, Context appContext) {
        C9111n c9111n;
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        C9111n c9111n2 = f34229h;
        Long lM39199e = c9111n2 != null ? c9111n2.m39199e() : null;
        if (f34229h == null) {
            f34229h = new C9111n(Long.valueOf(j10), null, null, 4, null);
            String str = f34231j;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            C9112o.m39211b(activityName, null, str, appContext);
        } else if (lM39199e != null) {
            long jLongValue = j10 - lM39199e.longValue();
            if (jLongValue > f34222a.m39144o() * 1000) {
                C9112o.m39213d(activityName, f34229h, f34231j);
                String str2 = f34231j;
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                C9112o.m39211b(activityName, null, str2, appContext);
                f34229h = new C9111n(Long.valueOf(j10), null, null, 4, null);
            } else if (jLongValue > 1000 && (c9111n = f34229h) != null) {
                c9111n.m39202h();
            }
        }
        C9111n c9111n3 = f34229h;
        if (c9111n3 != null) {
            c9111n3.m39205k(Long.valueOf(j10));
        }
        C9111n c9111n4 = f34229h;
        if (c9111n4 != null) {
            c9111n4.m39207m();
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m39155z(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (f34230i.compareAndSet(false, true)) {
            C6149s.m26307a(C6149s.b.CodelessEvents, new C6149s.a() { // from class: u1.a
                @Override // p366e3.C6149s.a
                /* JADX INFO: renamed from: a */
                public final void mo18966a(boolean z10) {
                    C9104g.m39129A(z10);
                }
            });
            f34231j = str;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }
}
