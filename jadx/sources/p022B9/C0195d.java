package p022B9;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0195d implements InterfaceC0202k {

    /* JADX INFO: renamed from: b */
    private final Lock f701b;

    public C0195d(Lock lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.f701b = lock;
    }

    /* JADX INFO: renamed from: a */
    protected final Lock m758a() {
        return this.f701b;
    }

    @Override // p022B9.InterfaceC0202k
    public void lock() {
        this.f701b.lock();
    }

    @Override // p022B9.InterfaceC0202k
    public void unlock() {
        this.f701b.unlock();
    }

    public /* synthetic */ C0195d(Lock lock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
