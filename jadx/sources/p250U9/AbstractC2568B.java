package p250U9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import p190P9.InterfaceC1959P0;

/* JADX INFO: renamed from: U9.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2568B extends AbstractC2588c implements InterfaceC1959P0 {

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9141d = AtomicIntegerFieldUpdater.newUpdater(AbstractC2568B.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f9142c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC2568B(long j10, AbstractC2568B abstractC2568B, int i10) {
        super(abstractC2568B);
        this.f9142c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // p250U9.AbstractC2588c
    /* JADX INFO: renamed from: k */
    public boolean mo9994k() {
        return f9141d.get(this) == mo8522r() && !m10057l();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m9995p() {
        return f9141d.addAndGet(this, -65536) == mo8522r() && !m10057l();
    }

    /* JADX INFO: renamed from: r */
    public abstract int mo8522r();

    /* JADX INFO: renamed from: s */
    public abstract void mo8523s(int i10, Throwable th, CoroutineContext coroutineContext);

    /* JADX INFO: renamed from: t */
    public final void m9996t() {
        if (f9141d.incrementAndGet(this) == mo8522r()) {
            m10059n();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m9997u() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9141d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == mo8522r() && !m10057l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
