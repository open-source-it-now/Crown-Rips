package com.google.android.play.integrity.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC5394X implements Runnable {

    /* JADX INFO: renamed from: a */
    private final TaskCompletionSource f21583a;

    AbstractRunnableC5394X() {
        this.f21583a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo23762a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f21583a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo23763b();

    /* JADX INFO: renamed from: c */
    final TaskCompletionSource m23839c() {
        return this.f21583a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo23763b();
        } catch (Exception e10) {
            mo23762a(e10);
        }
    }

    public AbstractRunnableC5394X(TaskCompletionSource taskCompletionSource) {
        this.f21583a = taskCompletionSource;
    }
}
