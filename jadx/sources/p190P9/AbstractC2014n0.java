package p190P9;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: P9.n0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2014n0 extends AbstractC2010l0 {
    /* JADX INFO: renamed from: P1 */
    protected abstract Thread mo7673P1();

    /* JADX INFO: renamed from: Q1 */
    protected void mo7674Q1(long j10, AbstractC2012m0.c cVar) {
        RunnableC1967U.f6946o.m7783e2(j10, cVar);
    }

    /* JADX INFO: renamed from: R1 */
    protected final void m7796R1() {
        Thread threadMo7673P1 = mo7673P1();
        if (Thread.currentThread() != threadMo7673P1) {
            AbstractC1985c.m7703a();
            LockSupport.unpark(threadMo7673P1);
        }
    }
}
