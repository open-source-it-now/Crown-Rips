package p459l5;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: l5.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8185t extends AbstractRunnableC8182q {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskCompletionSource f31098b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ AbstractRunnableC8182q f31099c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C8163A f31100d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C8185t(C8163A c8163a, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, AbstractRunnableC8182q abstractRunnableC8182q) {
        super(taskCompletionSource);
        this.f31100d = c8163a;
        this.f31098b = taskCompletionSource2;
        this.f31099c = abstractRunnableC8182q;
    }

    @Override // p459l5.AbstractRunnableC8182q
    /* JADX INFO: renamed from: a */
    public final void mo34089a() {
        synchronized (this.f31100d.f31068f) {
            try {
                C8163A.m35183n(this.f31100d, this.f31098b);
                if (this.f31100d.f31073k.getAndIncrement() > 0) {
                    this.f31100d.f31064b.m35212c("Already connected to the service.", new Object[0]);
                }
                C8163A.m35185p(this.f31100d, this.f31099c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
