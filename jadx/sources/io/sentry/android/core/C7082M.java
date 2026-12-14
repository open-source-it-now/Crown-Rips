package io.sentry.android.core;

import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.AbstractC6964J3;
import io.sentry.AbstractC7487l;
import io.sentry.C7524o3;
import io.sentry.C7528p1;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.profilemeasurements.C7531a;
import io.sentry.profilemeasurements.C7532b;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7082M {

    /* JADX INFO: renamed from: b */
    private final File f27926b;

    /* JADX INFO: renamed from: c */
    private final int f27927c;

    /* JADX INFO: renamed from: f */
    private String f27930f;

    /* JADX INFO: renamed from: g */
    private final C7175E f27931g;

    /* JADX INFO: renamed from: l */
    private final InterfaceC7405d0 f27936l;

    /* JADX INFO: renamed from: m */
    private final ILogger f27937m;

    /* JADX INFO: renamed from: a */
    private long f27925a = 0;

    /* JADX INFO: renamed from: d */
    private Future f27928d = null;

    /* JADX INFO: renamed from: e */
    private File f27929e = null;

    /* JADX INFO: renamed from: h */
    private final ArrayDeque f27932h = new ArrayDeque();

    /* JADX INFO: renamed from: i */
    private final ArrayDeque f27933i = new ArrayDeque();

    /* JADX INFO: renamed from: j */
    private final ArrayDeque f27934j = new ArrayDeque();

    /* JADX INFO: renamed from: k */
    private final Map f27935k = new HashMap();

    /* JADX INFO: renamed from: n */
    private volatile boolean f27938n = false;

    /* JADX INFO: renamed from: o */
    protected final C7678a f27939o = new C7678a();

    /* JADX INFO: renamed from: io.sentry.android.core.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C7175E.b {

        /* JADX INFO: renamed from: a */
        float f27940a = 0.0f;

        a() {
        }

        @Override // io.sentry.android.core.internal.util.C7175E.b
        /* JADX INFO: renamed from: d */
        public void mo30987d(long j10, long j11, long j12, long j13, boolean z10, boolean z11, float f10) {
            long jMo31898f = new C7524o3().mo31898f();
            long jNanoTime = ((j11 - System.nanoTime()) + SystemClock.elapsedRealtimeNanos()) - C7082M.this.f27925a;
            if (jNanoTime < 0) {
                return;
            }
            if (z11) {
                C7082M.this.f27934j.addLast(new C7532b(Long.valueOf(jNanoTime), Long.valueOf(j12), jMo31898f));
            } else if (z10) {
                C7082M.this.f27933i.addLast(new C7532b(Long.valueOf(jNanoTime), Long.valueOf(j12), jMo31898f));
            }
            if (f10 != this.f27940a) {
                this.f27940a = f10;
                C7082M.this.f27932h.addLast(new C7532b(Long.valueOf(jNanoTime), Float.valueOf(f10), jMo31898f));
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final long f27942a;

        /* JADX INFO: renamed from: b */
        public final long f27943b;

        /* JADX INFO: renamed from: c */
        public final File f27944c;

        /* JADX INFO: renamed from: d */
        public final Map f27945d;

        /* JADX INFO: renamed from: e */
        public final boolean f27946e;

        public b(long j10, long j11, boolean z10, File file, Map map) {
            this.f27942a = j10;
            this.f27944c = file;
            this.f27943b = j11;
            this.f27945d = map;
            this.f27946e = z10;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.M$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f27947a;

        /* JADX INFO: renamed from: b */
        public final long f27948b;

        /* JADX INFO: renamed from: c */
        public final Date f27949c;

        public c(long j10, long j11, Date date) {
            this.f27947a = j10;
            this.f27948b = j11;
            this.f27949c = date;
        }
    }

    public C7082M(String str, int i10, C7175E c7175e, InterfaceC7405d0 interfaceC7405d0, ILogger iLogger) {
        this.f27926b = new File((String) AbstractC7706w.m33458c(str, "TracesFilesDirPath is required"));
        this.f27927c = i10;
        this.f27937m = (ILogger) AbstractC7706w.m33458c(iLogger, "Logger is required");
        this.f27936l = interfaceC7405d0;
        this.f27931g = (C7175E) AbstractC7706w.m33458c(c7175e, "SentryFrameMetricsCollector is required");
    }

    /* JADX INFO: renamed from: i */
    private void m30982i(List list) {
        long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f27925a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C7528p1 c7528p1 = (C7528p1) it.next();
                        long jM32514b = c7528p1.m32514b();
                        long j10 = jM32514b + jElapsedRealtimeNanos;
                        Double dM32513a = c7528p1.m32513a();
                        Long lM32515c = c7528p1.m32515c();
                        Long lM32516d = c7528p1.m32516d();
                        if (dM32513a != null) {
                            arrayDeque3.add(new C7532b(Long.valueOf(j10), dM32513a, jM32514b));
                        }
                        if (lM32515c != null) {
                            arrayDeque.add(new C7532b(Long.valueOf(j10), lM32515c, jM32514b));
                        }
                        if (lM32516d != null) {
                            arrayDeque2.add(new C7532b(Long.valueOf(j10), lM32516d, jM32514b));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f27935k.put("cpu_usage", new C7531a("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f27935k.put("memory_footprint", new C7531a("byte", arrayDeque));
            }
            if (arrayDeque2.isEmpty()) {
                return;
            }
            this.f27935k.put("memory_native_footprint", new C7531a("byte", arrayDeque2));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m30983f() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27939o.m33360a();
        try {
            Future future = this.f27928d;
            if (future != null) {
                future.cancel(true);
                this.f27928d = null;
            }
            if (this.f27938n) {
                m30984g(true, null);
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

    /* JADX INFO: renamed from: g */
    public b m30984g(boolean z10, List list) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27939o.m33360a();
        try {
            if (!this.f27938n) {
                this.f27937m.mo30530c(EnumC7422f3.WARNING, "Profiler not running", new Object[0]);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            try {
                Debug.stopMethodTracing();
            } catch (Throwable th) {
                try {
                    this.f27937m.mo30529b(EnumC7422f3.ERROR, "Error while stopping profiling: ", th);
                } catch (Throwable th2) {
                    this.f27938n = false;
                    throw th2;
                }
            }
            this.f27938n = false;
            this.f27931g.m31259m(this.f27930f);
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            if (this.f27929e == null) {
                this.f27937m.mo30530c(EnumC7422f3.ERROR, "Trace file does not exists", new Object[0]);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            if (!this.f27933i.isEmpty()) {
                this.f27935k.put("slow_frame_renders", new C7531a("nanosecond", this.f27933i));
            }
            if (!this.f27934j.isEmpty()) {
                this.f27935k.put("frozen_frame_renders", new C7531a("nanosecond", this.f27934j));
            }
            if (!this.f27932h.isEmpty()) {
                this.f27935k.put("screen_frame_rates", new C7531a("hz", this.f27932h));
            }
            m30982i(list);
            Future future = this.f27928d;
            if (future != null) {
                future.cancel(true);
                this.f27928d = null;
            }
            b bVar = new b(jElapsedRealtimeNanos, elapsedCpuTime, z10, this.f27929e, this.f27935k);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return bVar;
        } catch (Throwable th3) {
            if (interfaceC7411e0M33360a == null) {
                throw th3;
            }
            try {
                interfaceC7411e0M33360a.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    boolean m30985h() {
        return this.f27938n;
    }

    /* JADX INFO: renamed from: j */
    public c m30986j() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27939o.m33360a();
        try {
            int i10 = this.f27927c;
            if (i10 == 0) {
                this.f27937m.mo30530c(EnumC7422f3.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i10));
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            if (this.f27938n) {
                this.f27937m.mo30530c(EnumC7422f3.WARNING, "Profiling has already started...", new Object[0]);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            this.f27929e = new File(this.f27926b, AbstractC6964J3.m30539a() + ".trace");
            this.f27935k.clear();
            this.f27932h.clear();
            this.f27933i.clear();
            this.f27934j.clear();
            this.f27930f = this.f27931g.m31258l(new a());
            try {
                InterfaceC7405d0 interfaceC7405d0 = this.f27936l;
                if (interfaceC7405d0 != null) {
                    this.f27928d = interfaceC7405d0.mo30826c(new Runnable() { // from class: io.sentry.android.core.L
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f27923a.m30984g(true, null);
                        }
                    }, 30000L);
                }
            } catch (RejectedExecutionException e10) {
                this.f27937m.mo30529b(EnumC7422f3.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e10);
            }
            this.f27925a = SystemClock.elapsedRealtimeNanos();
            Date dateM32407d = AbstractC7487l.m32407d();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            try {
                Debug.startMethodTracingSampling(this.f27929e.getPath(), 3000000, this.f27927c);
                this.f27938n = true;
                c cVar = new c(this.f27925a, elapsedCpuTime, dateM32407d);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return cVar;
            } catch (Throwable th) {
                m30984g(false, null);
                this.f27937m.mo30529b(EnumC7422f3.ERROR, "Unable to start a profile: ", th);
                this.f27938n = false;
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
        } catch (Throwable th2) {
            if (interfaceC7411e0M33360a == null) {
                throw th2;
            }
            try {
                interfaceC7411e0M33360a.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }
}
