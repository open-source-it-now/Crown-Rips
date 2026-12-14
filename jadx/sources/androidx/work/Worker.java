package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {
    C3947c mFuture;

    /* JADX INFO: renamed from: androidx.work.Worker$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3920a implements Runnable {
        RunnableC3920a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.mFuture.mo17963o(Worker.this.doWork());
            } catch (Throwable th) {
                Worker.this.mFuture.mo17964p(th);
            }
        }
    }

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract ListenableWorker.AbstractC3919a doWork();

    @Override // androidx.work.ListenableWorker
    public final ListenableFuture startWork() {
        this.mFuture = C3947c.m17973s();
        getBackgroundExecutor().execute(new RunnableC3920a());
        return this.mFuture;
    }
}
