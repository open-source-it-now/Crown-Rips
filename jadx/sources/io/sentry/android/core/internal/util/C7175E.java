package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import io.sentry.AbstractC6964J3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.android.core.AbstractC7205k0;
import io.sentry.android.core.C7133e0;
import io.sentry.util.AbstractC7706w;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7175E implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: t */
    private static final long f28262t = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: u */
    private static final long f28263u = TimeUnit.MILLISECONDS.toNanos(700);

    /* JADX INFO: renamed from: a */
    private final C7133e0 f28264a;

    /* JADX INFO: renamed from: b */
    private final Set f28265b;

    /* JADX INFO: renamed from: c */
    private final ILogger f28266c;

    /* JADX INFO: renamed from: d */
    private Handler f28267d;

    /* JADX INFO: renamed from: e */
    private WeakReference f28268e;

    /* JADX INFO: renamed from: f */
    private final Map f28269f;

    /* JADX INFO: renamed from: i */
    private boolean f28270i;

    /* JADX INFO: renamed from: n */
    private final c f28271n;

    /* JADX INFO: renamed from: o */
    private Window.OnFrameMetricsAvailableListener f28272o;

    /* JADX INFO: renamed from: p */
    private Choreographer f28273p;

    /* JADX INFO: renamed from: q */
    private Field f28274q;

    /* JADX INFO: renamed from: r */
    private long f28275r;

    /* JADX INFO: renamed from: s */
    private long f28276s;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements c {
        a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.E$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: d */
        void mo30987d(long j10, long j11, long j12, long j13, boolean z10, boolean z11, float f10);
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.E$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        default void m31260a(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler) {
            if (onFrameMetricsAvailableListener == null) {
                return;
            }
            window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
        }

        /* JADX INFO: renamed from: b */
        default void m31261b(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
            if (onFrameMetricsAvailableListener == null) {
                return;
            }
            window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
        }
    }

    public C7175E(Context context, ILogger iLogger, C7133e0 c7133e0) {
        this(context, iLogger, c7133e0, new a());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31245a(C7175E c7175e, ILogger iLogger) {
        c7175e.getClass();
        try {
            c7175e.f28273p = Choreographer.getInstance();
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m31246b(C7175E c7175e, Window window) {
        if (c7175e.f28265b.add(window)) {
            try {
                c7175e.f28271n.m31260a(window, c7175e.f28272o, c7175e.f28267d);
            } catch (Throwable th) {
                c7175e.f28266c.mo30529b(EnumC7422f3.ERROR, "Failed to add frameMetricsAvailableListener", th);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m31247c(C7175E c7175e, Window window) {
        c7175e.getClass();
        try {
            if (c7175e.f28265b.remove(window)) {
                c7175e.f28271n.m31261b(window, c7175e.f28272o);
            }
        } catch (Throwable th) {
            c7175e.f28266c.mo30529b(EnumC7422f3.ERROR, "Failed to remove frameMetricsAvailableListener", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m31249e(C7175E c7175e, C7133e0 c7133e0, Window window, FrameMetrics frameMetrics, int i10) {
        c7175e.getClass();
        long jNanoTime = System.nanoTime();
        float refreshRate = c7133e0.m31140d() >= 30 ? window.getContext().getDisplay().getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
        float f10 = f28262t;
        long jM31250f = c7175e.m31250f(frameMetrics);
        long jMax = Math.max(0L, jM31250f - ((long) (f10 / refreshRate)));
        long jM31251g = c7175e.m31251g(frameMetrics);
        if (jM31251g < 0) {
            jM31251g = jNanoTime - jM31250f;
        }
        long jMax2 = Math.max(jM31251g, c7175e.f28276s);
        if (jMax2 == c7175e.f28275r) {
            return;
        }
        c7175e.f28275r = jMax2;
        c7175e.f28276s = jMax2 + jM31250f;
        boolean zM31253j = m31253j(jM31250f, (long) (f10 / (refreshRate - 1.0f)));
        boolean z10 = zM31253j && m31252i(jM31250f);
        Iterator it = c7175e.f28269f.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo30987d(jMax2, c7175e.f28276s, jM31250f, jMax, zM31253j, z10, refreshRate);
        }
    }

    /* JADX INFO: renamed from: f */
    private long m31250f(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
    }

    /* JADX INFO: renamed from: g */
    private long m31251g(FrameMetrics frameMetrics) {
        return this.f28264a.m31140d() >= 26 ? frameMetrics.getMetric(10) : m31257h();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m31252i(long j10) {
        return j10 > f28263u;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m31253j(long j10, long j11) {
        return j10 > j11;
    }

    /* JADX INFO: renamed from: k */
    private void m31254k(Window window) {
        WeakReference weakReference = this.f28268e;
        if (weakReference == null || weakReference.get() != window) {
            this.f28268e = new WeakReference(window);
            m31256o();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m31255n(final Window window) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.A
            @Override // java.lang.Runnable
            public final void run() {
                C7175E.m31247c(this.f28255a, window);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private void m31256o() {
        WeakReference weakReference = this.f28268e;
        final Window window = weakReference != null ? (Window) weakReference.get() : null;
        if (window == null || !this.f28270i || this.f28269f.isEmpty() || this.f28267d == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.z
            @Override // java.lang.Runnable
            public final void run() {
                C7175E.m31246b(this.f28336a, window);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public long m31257h() {
        Field field;
        Choreographer choreographer = this.f28273p;
        if (choreographer == null || (field = this.f28274q) == null) {
            return -1L;
        }
        try {
            Long l10 = (Long) field.get(choreographer);
            if (l10 != null) {
                return l10.longValue();
            }
            return -1L;
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: l */
    public String m31258l(b bVar) {
        if (!this.f28270i) {
            return null;
        }
        String strM30539a = AbstractC6964J3.m30539a();
        this.f28269f.put(strM30539a, bVar);
        m31256o();
        return strM30539a;
    }

    /* JADX INFO: renamed from: m */
    public void m31259m(String str) {
        if (this.f28270i) {
            if (str != null) {
                this.f28269f.remove(str);
            }
            WeakReference weakReference = this.f28268e;
            Window window = weakReference != null ? (Window) weakReference.get() : null;
            if (window == null || !this.f28269f.isEmpty()) {
                return;
            }
            m31255n(window);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m31254k(activity.getWindow());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m31255n(activity.getWindow());
        WeakReference weakReference = this.f28268e;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.f28268e = null;
    }

    public C7175E(Context context, final ILogger iLogger, final C7133e0 c7133e0, c cVar) {
        this.f28265b = new CopyOnWriteArraySet();
        this.f28269f = new ConcurrentHashMap();
        this.f28270i = false;
        this.f28275r = 0L;
        this.f28276s = 0L;
        Context context2 = (Context) AbstractC7706w.m33458c(AbstractC7205k0.m31348g(context), "The context is required");
        this.f28266c = (ILogger) AbstractC7706w.m33458c(iLogger, "Logger is required");
        this.f28264a = (C7133e0) AbstractC7706w.m33458c(c7133e0, "BuildInfoProvider is required");
        this.f28271n = (c) AbstractC7706w.m33458c(cVar, "WindowFrameMetricsManager is required");
        if ((context2 instanceof Application) && c7133e0.m31140d() >= 24) {
            this.f28270i = true;
            HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
            handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.B
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    iLogger.mo30529b(EnumC7422f3.ERROR, "Error during frames measurements.", th);
                }
            });
            handlerThread.start();
            this.f28267d = new Handler(handlerThread.getLooper());
            ((Application) context2).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.C
                @Override // java.lang.Runnable
                public final void run() {
                    C7175E.m31245a(this.f28258a, iLogger);
                }
            });
            try {
                Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                this.f28274q = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                iLogger.mo30529b(EnumC7422f3.ERROR, "Unable to get the frame timestamp from the choreographer: ", e10);
            }
            this.f28272o = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.D
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                    C7175E.m31249e(this.f28260a, c7133e0, window, frameMetrics, i10);
                }
            };
        }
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
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }
}
