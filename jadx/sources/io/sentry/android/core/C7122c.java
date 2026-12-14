package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.transport.InterfaceC7651o;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7122c extends Thread {

    /* JADX INFO: renamed from: a */
    private final boolean f28104a;

    /* JADX INFO: renamed from: b */
    private final a f28105b;

    /* JADX INFO: renamed from: c */
    private final C7075I0 f28106c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7651o f28107d;

    /* JADX INFO: renamed from: e */
    private long f28108e;

    /* JADX INFO: renamed from: f */
    private final long f28109f;

    /* JADX INFO: renamed from: i */
    private final ILogger f28110i;

    /* JADX INFO: renamed from: n */
    private volatile long f28111n;

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f28112o;

    /* JADX INFO: renamed from: p */
    private final Context f28113p;

    /* JADX INFO: renamed from: q */
    private final Runnable f28114q;

    /* JADX INFO: renamed from: io.sentry.android.core.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31035a(ApplicationNotResponding applicationNotResponding);
    }

    C7122c(long j10, boolean z10, a aVar, ILogger iLogger, Context context) {
        this(new InterfaceC7651o() { // from class: io.sentry.android.core.a
            @Override // io.sentry.transport.InterfaceC7651o
            /* JADX INFO: renamed from: a */
            public final long mo31068a() {
                return SystemClock.uptimeMillis();
            }
        }, j10, 500L, z10, aVar, iLogger, new C7075I0(), context);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31069a(C7122c c7122c, InterfaceC7651o interfaceC7651o) {
        c7122c.getClass();
        c7122c.f28111n = interfaceC7651o.mo31068a();
        c7122c.f28112o.set(false);
    }

    /* JADX INFO: renamed from: c */
    private boolean m31071c() {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) this.f28113p.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        try {
            processesInErrorState = activityManager.getProcessesInErrorState();
        } catch (Throwable th) {
            this.f28110i.mo30529b(EnumC7422f3.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
            processesInErrorState = null;
        }
        if (processesInErrorState == null) {
            return false;
        }
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (it.hasNext()) {
            if (it.next().condition == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f28114q.run();
        while (!isInterrupted()) {
            this.f28106c.m30954b(this.f28114q);
            try {
                Thread.sleep(this.f28108e);
                if (this.f28107d.mo31068a() - this.f28111n > this.f28109f) {
                    if (!this.f28104a && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        this.f28110i.mo30530c(EnumC7422f3.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.f28112o.set(true);
                    } else if (m31071c() && this.f28112o.compareAndSet(false, true)) {
                        this.f28105b.mo31035a(new ApplicationNotResponding("Application Not Responding for at least " + this.f28109f + " ms.", this.f28106c.m30953a()));
                    }
                }
            } catch (InterruptedException e10) {
                try {
                    Thread.currentThread().interrupt();
                    this.f28110i.mo30530c(EnumC7422f3.WARNING, "Interrupted: %s", e10.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.f28110i.mo30530c(EnumC7422f3.WARNING, "Failed to interrupt due to SecurityException: %s", e10.getMessage());
                    return;
                }
            }
        }
    }

    C7122c(final InterfaceC7651o interfaceC7651o, long j10, long j11, boolean z10, a aVar, ILogger iLogger, C7075I0 c7075i0, Context context) {
        super("|ANR-WatchDog|");
        this.f28111n = 0L;
        this.f28112o = new AtomicBoolean(false);
        this.f28107d = interfaceC7651o;
        this.f28109f = j10;
        this.f28108e = j11;
        this.f28104a = z10;
        this.f28105b = aVar;
        this.f28110i = iLogger;
        this.f28106c = c7075i0;
        this.f28113p = context;
        this.f28114q = new Runnable() { // from class: io.sentry.android.core.b
            @Override // java.lang.Runnable
            public final void run() {
                C7122c.m31069a(this.f28101a, interfaceC7651o);
            }
        };
        if (j10 < this.f28108e * 2) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", Long.valueOf(this.f28108e * 2)));
        }
    }
}
