package p521q5;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: q5.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC8728j implements Runnable {

    /* JADX INFO: renamed from: a */
    private final TaskCompletionSource f32705a;

    AbstractRunnableC8728j() {
        this.f32705a = null;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo37144a();

    /* JADX INFO: renamed from: b */
    final TaskCompletionSource m37432b() {
        return this.f32705a;
    }

    /* JADX INFO: renamed from: c */
    public final void m37433c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f32705a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo37144a();
        } catch (Exception e10) {
            m37433c(e10);
        }
    }

    public AbstractRunnableC8728j(TaskCompletionSource taskCompletionSource) {
        this.f32705a = taskCompletionSource;
    }
}
