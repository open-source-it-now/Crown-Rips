package p074G1;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: G1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC0778h implements Runnable {

    /* JADX INFO: renamed from: a */
    protected final AtomicInteger f2542a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public void m3097a() {
        if (this.f2542a.compareAndSet(0, 2)) {
            mo3100d();
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo3098b(Object obj);

    /* JADX INFO: renamed from: c */
    protected abstract Object mo3099c();

    /* JADX INFO: renamed from: d */
    protected abstract void mo3100d();

    /* JADX INFO: renamed from: e */
    protected abstract void mo3101e(Exception exc);

    /* JADX INFO: renamed from: f */
    protected abstract void mo3102f(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2542a.compareAndSet(0, 1)) {
            try {
                Object objMo3099c = mo3099c();
                this.f2542a.set(3);
                try {
                    mo3102f(objMo3099c);
                } finally {
                    mo3098b(objMo3099c);
                }
            } catch (Exception e10) {
                this.f2542a.set(4);
                mo3101e(e10);
            }
        }
    }
}
