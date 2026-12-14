package p190P9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P9.z0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2038z0 extends AbstractC1941G0 {

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7026f = AtomicIntegerFieldUpdater.newUpdater(C2038z0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e */
    private final Function1 f7027e;

    public C2038z0(Function1 function1) {
        this.f7027e = function1;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: v */
    public boolean mo7481v() {
        return true;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: w */
    public void mo7482w(Throwable th) {
        if (f7026f.compareAndSet(this, 0, 1)) {
            this.f7027e.invoke(th);
        }
    }
}
