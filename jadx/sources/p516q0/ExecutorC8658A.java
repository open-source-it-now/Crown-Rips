package p516q0;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q0.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC8658A implements Executor {

    /* JADX INFO: renamed from: a */
    private final Executor f32512a;

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f32513b;

    /* JADX INFO: renamed from: c */
    private Runnable f32514c;

    /* JADX INFO: renamed from: d */
    private final Object f32515d;

    public ExecutorC8658A(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f32512a = executor;
        this.f32513b = new ArrayDeque();
        this.f32515d = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m37230b(Runnable command, ExecutorC8658A this$0) {
        Intrinsics.checkNotNullParameter(command, "$command");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            command.run();
        } finally {
            this$0.m37231d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m37231d() {
        synchronized (this.f32515d) {
            try {
                Object objPoll = this.f32513b.poll();
                Runnable runnable = (Runnable) objPoll;
                this.f32514c = runnable;
                if (objPoll != null) {
                    this.f32512a.execute(runnable);
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        synchronized (this.f32515d) {
            try {
                this.f32513b.offer(new Runnable() { // from class: q0.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorC8658A.m37230b(command, this);
                    }
                });
                if (this.f32514c == null) {
                    m37231d();
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
