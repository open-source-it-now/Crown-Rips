package p074G1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: G1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0779i extends AbstractScheduledExecutorServiceC0775e {

    /* JADX INFO: renamed from: b */
    private static C0779i f2543b;

    private C0779i() {
        super(new Handler(Looper.getMainLooper()));
    }

    /* JADX INFO: renamed from: A */
    public static C0779i m3103A() {
        if (f2543b == null) {
            f2543b = new C0779i();
        }
        return f2543b;
    }

    @Override // p074G1.AbstractScheduledExecutorServiceC0775e, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (m3090g()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
