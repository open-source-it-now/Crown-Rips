package p147M2;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1470B implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    private final int f4727a;

    /* JADX INFO: renamed from: b */
    private final String f4728b;

    /* JADX INFO: renamed from: c */
    private final boolean f4729c;

    /* JADX INFO: renamed from: d */
    private final AtomicInteger f4730d;

    public ThreadFactoryC1470B(int i10, String prefix, boolean z10) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.f4727a = i10;
        this.f4728b = prefix;
        this.f4729c = z10;
        this.f4730d = new AtomicInteger(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m5413b(ThreadFactoryC1470B this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        try {
            Process.setThreadPriority(this$0.f4727a);
        } catch (Throwable unused) {
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        String str;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Runnable runnable2 = new Runnable() { // from class: M2.A
            @Override // java.lang.Runnable
            public final void run() {
                ThreadFactoryC1470B.m5413b(this.f4725a, runnable);
            }
        };
        if (this.f4729c) {
            str = this.f4728b + "-" + this.f4730d.getAndIncrement();
        } else {
            str = this.f4728b;
        }
        return new Thread(runnable2, str);
    }
}
