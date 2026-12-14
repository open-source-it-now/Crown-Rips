package p181P0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p169O0.ExecutorC1772j;

/* JADX INFO: renamed from: P0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1895b implements InterfaceC1894a {

    /* JADX INFO: renamed from: a */
    private final ExecutorC1772j f6792a;

    /* JADX INFO: renamed from: b */
    private final Handler f6793b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    private final Executor f6794c = new a();

    /* JADX INFO: renamed from: P0.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C1895b.this.m7361c(runnable);
        }
    }

    public C1895b(Executor executor) {
        this.f6792a = new ExecutorC1772j(executor);
    }

    @Override // p181P0.InterfaceC1894a
    /* JADX INFO: renamed from: a */
    public Executor mo7359a() {
        return this.f6794c;
    }

    @Override // p181P0.InterfaceC1894a
    /* JADX INFO: renamed from: b */
    public void mo7360b(Runnable runnable) {
        this.f6792a.execute(runnable);
    }

    /* JADX INFO: renamed from: c */
    public void m7361c(Runnable runnable) {
        this.f6793b.post(runnable);
    }

    @Override // p181P0.InterfaceC1894a
    public ExecutorC1772j getBackgroundExecutor() {
        return this.f6792a;
    }
}
