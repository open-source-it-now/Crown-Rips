package p190P9;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;

/* JADX INFO: renamed from: P9.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC1967U extends AbstractC2012m0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: o */
    public static final RunnableC1967U f6946o;

    /* JADX INFO: renamed from: p */
    private static final long f6947p;

    static {
        Long l10;
        RunnableC1967U runnableC1967U = new RunnableC1967U();
        f6946o = runnableC1967U;
        AbstractC2010l0.m7757J1(runnableC1967U, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f6947p = timeUnit.toNanos(l10.longValue());
    }

    private RunnableC1967U() {
    }

    /* JADX INFO: renamed from: j2 */
    private final synchronized void m7667j2() {
        if (m7670m2()) {
            debugStatus = 3;
            m7782d2();
            Intrinsics.m34620e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: k2 */
    private final synchronized Thread m7668k2() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f6946o.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX INFO: renamed from: l2 */
    private final boolean m7669l2() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: m2 */
    private final boolean m7670m2() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: n2 */
    private final synchronized boolean m7671n2() {
        if (m7670m2()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.m34620e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: o2 */
    private final void m7672o2() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p190P9.AbstractC2014n0
    /* JADX INFO: renamed from: P1 */
    protected Thread mo7673P1() {
        Thread thread = _thread;
        return thread == null ? m7668k2() : thread;
    }

    @Override // p190P9.AbstractC2014n0
    /* JADX INFO: renamed from: Q1 */
    protected void mo7674Q1(long j10, AbstractC2012m0.c cVar) {
        m7672o2();
    }

    @Override // p190P9.AbstractC2012m0
    /* JADX INFO: renamed from: V1 */
    public void mo7675V1(Runnable runnable) {
        if (m7669l2()) {
            m7672o2();
        }
        super.mo7675V1(runnable);
    }

    @Override // p190P9.AbstractC2012m0, p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: i */
    public InterfaceC2001h0 mo7676i(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return m7784g2(j10, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM7781b2;
        C1978Z0.f6950a.m7694d(this);
        AbstractC1985c.m7703a();
        try {
            if (!m7671n2()) {
                if (zM7781b2) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo7764M1 = mo7764M1();
                if (jMo7764M1 == Long.MAX_VALUE) {
                    AbstractC1985c.m7703a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f6947p + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zM7781b2) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo7764M1 = AbstractC8056f.m34713h(jMo7764M1, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jMo7764M1 > 0) {
                    if (m7670m2()) {
                        if (zM7781b2) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        AbstractC1985c.m7703a();
                        LockSupport.parkNanos(this, jMo7764M1);
                    }
                }
            }
        } finally {
            _thread = null;
            m7667j2();
            AbstractC1985c.m7703a();
            if (!m7781b2()) {
                mo7673P1();
            }
        }
    }

    @Override // p190P9.AbstractC2012m0, p190P9.AbstractC2010l0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return "DefaultExecutor";
    }
}
