package p190P9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import p250U9.AbstractC2595j;
import p250U9.C2567A;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1983b0 extends C2567A {

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f6955e = AtomicIntegerFieldUpdater.newUpdater(C1983b0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C1983b0(CoroutineContext coroutineContext, InterfaceC8486c interfaceC8486c) {
        super(coroutineContext, interfaceC8486c);
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m7700P0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6955e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f6955e.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: Q0 */
    private final boolean m7701Q0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6955e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f6955e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p250U9.C2567A, p190P9.AbstractC1979a
    /* JADX INFO: renamed from: I0 */
    protected void mo7695I0(Object obj) throws C1980a0 {
        if (m7700P0()) {
            return;
        }
        AbstractC2595j.m10075b(AbstractC8638b.m37194c(this.f9140d), AbstractC1936E.m7501a(obj, this.f9140d));
    }

    /* JADX INFO: renamed from: N0 */
    public final Object m7702N0() {
        if (m7701Q0()) {
            return AbstractC8638b.m37196e();
        }
        Object objM7638h = AbstractC1945I0.m7638h(m7581W());
        if (objM7638h instanceof C1932C) {
            throw ((C1932C) objM7638h).f6892a;
        }
        return objM7638h;
    }

    @Override // p250U9.C2567A, p190P9.C1943H0
    /* JADX INFO: renamed from: x */
    protected void mo7596x(Object obj) throws C1980a0 {
        mo7695I0(obj);
    }
}
