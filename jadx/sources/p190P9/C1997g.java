package p190P9;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1997g extends AbstractC1979a {

    /* JADX INFO: renamed from: d */
    private final Thread f6987d;

    /* JADX INFO: renamed from: e */
    private final AbstractC2010l0 f6988e;

    public C1997g(CoroutineContext coroutineContext, Thread thread, AbstractC2010l0 abstractC2010l0) {
        super(coroutineContext, true, true);
        this.f6987d = thread;
        this.f6988e = abstractC2010l0;
    }

    /* JADX INFO: renamed from: M0 */
    public final Object m7741M0() throws Throwable {
        AbstractC1985c.m7703a();
        try {
            AbstractC2010l0 abstractC2010l0 = this.f6988e;
            if (abstractC2010l0 != null) {
                AbstractC2010l0.m7757J1(abstractC2010l0, false, 1, null);
            }
            while (true) {
                try {
                    AbstractC2010l0 abstractC2010l1 = this.f6988e;
                    long jMo7764M1 = abstractC2010l1 != null ? abstractC2010l1.mo7764M1() : Long.MAX_VALUE;
                    if (isCompleted()) {
                        break;
                    }
                    AbstractC1985c.m7703a();
                    LockSupport.parkNanos(this, jMo7764M1);
                    if (Thread.interrupted()) {
                        m7572C(new InterruptedException());
                    }
                } catch (Throwable th) {
                    AbstractC2010l0 abstractC2010l2 = this.f6988e;
                    if (abstractC2010l2 != null) {
                        AbstractC2010l0.m7758m1(abstractC2010l2, false, 1, null);
                    }
                    throw th;
                }
            }
            AbstractC2010l0 abstractC2010l3 = this.f6988e;
            if (abstractC2010l3 != null) {
                AbstractC2010l0.m7758m1(abstractC2010l3, false, 1, null);
            }
            AbstractC1985c.m7703a();
            Object objM7638h = AbstractC1945I0.m7638h(m7581W());
            C1932C c1932c = objM7638h instanceof C1932C ? (C1932C) objM7638h : null;
            if (c1932c == null) {
                return objM7638h;
            }
            throw c1932c.f6892a;
        } catch (Throwable th2) {
            AbstractC1985c.m7703a();
            throw th2;
        }
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: d0 */
    protected boolean mo7586d0() {
        return true;
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: x */
    protected void mo7596x(Object obj) {
        if (Intrinsics.m34617b(Thread.currentThread(), this.f6987d)) {
            return;
        }
        Thread thread = this.f6987d;
        AbstractC1985c.m7703a();
        LockSupport.unpark(thread);
    }
}
