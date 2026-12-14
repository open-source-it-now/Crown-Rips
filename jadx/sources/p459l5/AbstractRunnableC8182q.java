package p459l5;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: l5.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC8182q implements Runnable {

    /* JADX INFO: renamed from: a */
    private final TaskCompletionSource f31094a;

    AbstractRunnableC8182q() {
        this.f31094a = null;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo34089a();

    /* JADX INFO: renamed from: b */
    final TaskCompletionSource m35214b() {
        return this.f31094a;
    }

    /* JADX INFO: renamed from: c */
    public final void m35215c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f31094a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo34089a();
        } catch (Exception e10) {
            m35215c(e10);
        }
    }

    public AbstractRunnableC8182q(TaskCompletionSource taskCompletionSource) {
        this.f31094a = taskCompletionSource;
    }
}
