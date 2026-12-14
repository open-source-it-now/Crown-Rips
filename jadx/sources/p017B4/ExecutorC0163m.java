package p017B4;

import java.util.concurrent.Executor;
import p065F4.AbstractC0616a;

/* JADX INFO: renamed from: B4.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class ExecutorC0163m implements Executor {

    /* JADX INFO: renamed from: a */
    private final Executor f609a;

    /* JADX INFO: renamed from: B4.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Runnable f610a;

        a(Runnable runnable) {
            this.f610a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f610a.run();
            } catch (Exception e10) {
                AbstractC0616a.m2530c("Executor", "Background execution failure.", e10);
            }
        }
    }

    ExecutorC0163m(Executor executor) {
        this.f609a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f609a.execute(new a(runnable));
    }
}
