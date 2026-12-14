package p022B9;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0194c extends C0195d {

    /* JADX INFO: renamed from: c */
    private final Runnable f699c;

    /* JADX INFO: renamed from: d */
    private final Function1 f700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0194c(Lock lock, Runnable checkCancelled, Function1 interruptedExceptionHandler) {
        super(lock);
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(checkCancelled, "checkCancelled");
        Intrinsics.checkNotNullParameter(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f699c = checkCancelled;
        this.f700d = interruptedExceptionHandler;
    }

    @Override // p022B9.C0195d, p022B9.InterfaceC0202k
    public void lock() {
        while (!m758a().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f699c.run();
            } catch (InterruptedException e10) {
                this.f700d.invoke(e10);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0194c(Runnable checkCancelled, Function1 interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        Intrinsics.checkNotNullParameter(checkCancelled, "checkCancelled");
        Intrinsics.checkNotNullParameter(interruptedExceptionHandler, "interruptedExceptionHandler");
    }
}
