package p366e3;

import com.facebook.C4322M;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6113I {

    /* JADX INFO: renamed from: a */
    private Object f23129a;

    /* JADX INFO: renamed from: b */
    private CountDownLatch f23130b;

    public C6113I(final Callable callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        this.f23130b = new CountDownLatch(1);
        C4322M.m19022u().execute(new FutureTask(new Callable() { // from class: e3.H
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C6113I.m25938b(this.f23127a, callable);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Void m25938b(C6113I this$0, Callable callable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callable, "$callable");
        try {
            this$0.f23129a = callable.call();
        } finally {
            CountDownLatch countDownLatch = this$0.f23130b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
