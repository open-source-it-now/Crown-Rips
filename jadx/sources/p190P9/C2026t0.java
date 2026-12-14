package p190P9;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import p250U9.AbstractC2586a;

/* JADX INFO: renamed from: P9.t0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2026t0 extends AbstractC2024s0 implements InterfaceC1975Y {

    /* JADX INFO: renamed from: d */
    private final Executor f7021d;

    public C2026t0(Executor executor) {
        this.f7021d = executor;
        AbstractC2586a.m10044a(mo7840k1());
    }

    /* JADX INFO: renamed from: m1 */
    private final void m7843m1(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        AbstractC1937E0.m7506c(coroutineContext, AbstractC2020q0.m7834a("The task was rejected", rejectedExecutionException));
    }

    /* JADX INFO: renamed from: q1 */
    private final ScheduledFuture m7844q1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            m7843m1(coroutineContext, e10);
            return null;
        }
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            Executor executorMo7840k1 = mo7840k1();
            AbstractC1985c.m7703a();
            executorMo7840k1.execute(runnable);
        } catch (RejectedExecutionException e10) {
            AbstractC1985c.m7703a();
            m7843m1(coroutineContext, e10);
            C1995f0.m7739b().mo7640C0(coroutineContext, runnable);
        }
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: F */
    public void mo7686F(long j10, InterfaceC2013n interfaceC2013n) {
        long j11;
        Executor executorMo7840k1 = mo7840k1();
        ScheduledFuture scheduledFutureM7844q1 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo7840k1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo7840k1 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            scheduledFutureM7844q1 = m7844q1(scheduledExecutorService, new RunnableC1966T0(this, interfaceC2013n), interfaceC2013n.getContext(), j11);
        } else {
            j11 = j10;
        }
        if (scheduledFutureM7844q1 != null) {
            AbstractC2021r.m7837c(interfaceC2013n, new C2009l(scheduledFutureM7844q1));
        } else {
            RunnableC1967U.f6946o.mo7686F(j11, interfaceC2013n);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorMo7840k1 = mo7840k1();
        ExecutorService executorService = executorMo7840k1 instanceof ExecutorService ? (ExecutorService) executorMo7840k1 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2026t0) && ((C2026t0) obj).mo7840k1() == mo7840k1();
    }

    public int hashCode() {
        return System.identityHashCode(mo7840k1());
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: i */
    public InterfaceC2001h0 mo7676i(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        long j11;
        Runnable runnable2;
        CoroutineContext coroutineContext2;
        Executor executorMo7840k1 = mo7840k1();
        ScheduledFuture scheduledFutureM7844q1 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo7840k1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo7840k1 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            runnable2 = runnable;
            coroutineContext2 = coroutineContext;
            scheduledFutureM7844q1 = m7844q1(scheduledExecutorService, runnable2, coroutineContext2, j11);
        } else {
            j11 = j10;
            runnable2 = runnable;
            coroutineContext2 = coroutineContext;
        }
        return scheduledFutureM7844q1 != null ? new C1998g0(scheduledFutureM7844q1) : RunnableC1967U.f6946o.mo7676i(j11, runnable2, coroutineContext2);
    }

    @Override // p190P9.AbstractC2024s0
    /* JADX INFO: renamed from: k1 */
    public Executor mo7840k1() {
        return this.f7021d;
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return mo7840k1().toString();
    }
}
