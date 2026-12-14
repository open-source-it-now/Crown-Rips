package p190P9;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2023s extends C1932C {

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7018c = AtomicIntegerFieldUpdater.newUpdater(C2023s.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C2023s(InterfaceC8486c interfaceC8486c, Throwable th, boolean z10) {
        if (th == null) {
            th = new CancellationException("Continuation " + interfaceC8486c + " was cancelled normally");
        }
        super(th, z10);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7839e() {
        return f7018c.compareAndSet(this, 0, 1);
    }
}
